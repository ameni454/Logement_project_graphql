package graphql;

import com.coxautodev.graphql.tools.GraphQLRootResolver;
import entity.Logement;
import repository.LogementRepository;

import java.util.List;

public class Query implements GraphQLRootResolver {
    private LogementRepository LogementRepository;

    public Query(LogementRepository Log) {
        this.LogementRepository = Log;
    }

    public List<Logement> getAllLogement() {
        return this.LogementRepository.getAllLogements();
    }
}