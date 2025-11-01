package com.facebook.graphservice.p016fb;

import com.facebook.common.fury.reliability.sapienz.SapienzStacktraceFlowCollector;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.graphservice.interfaces.GraphQLQuery;
import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.graphservice.interfaces.Tree;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.Map;
import java.util.concurrent.Executor;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.C03H;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C3CT;
import p000X.C49433No5;
import p000X.No7;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class GraphQLServiceDecorator implements GraphQLService {
    public final GraphQLService A00;

    @NeverInline
    public GraphQLServiceDecorator(GraphQLService graphQLService) {
        C24750yX.A0G(graphQLService, 1);
        this.A00 = graphQLService;
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public void appendEdgeForKey(String str, Tree tree) {
        C24750yX.A0G(tree, 1);
        this.A00.appendEdgeForKey(str, tree);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public void consumeBugReportToFile(File file) {
        this.A00.consumeBugReportToFile(file);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public GraphQLService.Token handleQuery(GraphQLQuery graphQLQuery, GraphQLService.DataCallbacks dataCallbacks, Executor executor, String str) {
        C24750yX.A0G(executor, 2);
        C3CT c3ct = SapienzStacktraceFlowCollector.A05;
        if (c3ct != null) {
            c3ct.A00(graphQLQuery.queryName());
        }
        String strQueryName = graphQLQuery.queryName();
        C24750yX.A0C(strQueryName);
        C49433No5 c49433No5 = new C49433No5();
        c49433No5.A01 = dataCallbacks;
        ReqContext reqContextA04 = C03H.A04(strQueryName, ReqContextTypeResolver.resolveName("graphql_java"));
        reqContextA04.close();
        c49433No5.A00 = reqContextA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        GraphQLService.Token tokenHandleQuery = this.A00.handleQuery(graphQLQuery, c49433No5, executor, null);
        C24750yX.A0C(tokenHandleQuery);
        return tokenHandleQuery;
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public GraphQLService.Token loadNextPageForKey(String str, int i, int i2, boolean z, Map map, GraphQLService.OperationCallbacks operationCallbacks, Executor executor, String str2, boolean z2) {
        C24750yX.A0G(map, 4);
        AbstractC93764aE.A14(operationCallbacks, executor, str2);
        No7 no7 = new No7();
        no7.A01 = operationCallbacks;
        no7.A00 = C03H.A03(str, ReqContextTypeResolver.resolveName("graphql_java"));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return this.A00.loadNextPageForKey(str, i, i2, false, map, no7, executor, str2, false);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public GraphQLService.Token loadPreviousPageForKey(String str, int i, Map map, GraphQLService.OperationCallbacks operationCallbacks, Executor executor, String str2, boolean z) {
        AbstractC93764aE.A0k(2, map, operationCallbacks, executor);
        C24750yX.A0G(str2, 5);
        No7 no7 = new No7();
        no7.A01 = operationCallbacks;
        no7.A00 = C03H.A03(str, ReqContextTypeResolver.resolveName("graphql_java"));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return this.A00.loadPreviousPageForKey(str, i, map, no7, executor, str2, false);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public void pandoAppendEdgeForKey(String str, Tree tree) {
        C24750yX.A0G(tree, 1);
        this.A00.pandoAppendEdgeForKey(str, tree);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public GraphQLService.Token pandoLoadNextPageForKey(String str, int i, int i2, boolean z, Map map, GraphQLService.OperationCallbacks operationCallbacks, String str2, Executor executor) {
        C24750yX.A0G(map, 4);
        AbstractC93764aE.A14(operationCallbacks, str2, executor);
        return this.A00.pandoLoadNextPageForKey(str, i, i2, false, map, operationCallbacks, str2, executor);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public GraphQLService.Token pandoLoadPreviousPageForKey(String str, int i, String str2, Map map, GraphQLService.OperationCallbacks operationCallbacks, Executor executor) {
        AbstractC93764aE.A0k(2, str2, map, operationCallbacks);
        C24750yX.A0G(executor, 5);
        return this.A00.pandoLoadPreviousPageForKey(str, i, str2, map, operationCallbacks, executor);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public void pandoPrependEdgeForKey(String str, Tree tree) {
        C24750yX.A0G(tree, 1);
        this.A00.pandoPrependEdgeForKey(str, tree);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public void prependEdgeForKey(String str, Tree tree) {
        C24750yX.A0G(tree, 1);
        this.A00.prependEdgeForKey(str, tree);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public void replaceEdgeForKey(String str, Tree tree, String str2) {
        C18P.A1I(tree, str2);
        this.A00.replaceEdgeForKey(str, tree, str2);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public GraphQLService.Token handleQuery(GraphQLQuery graphQLQuery, GraphQLService.DataCallbacks dataCallbacks, Executor executor) {
        AbstractC93754aD.A1K(graphQLQuery, executor);
        C3CT c3ct = SapienzStacktraceFlowCollector.A05;
        if (c3ct != null) {
            c3ct.A00(graphQLQuery.queryName());
        }
        String strQueryName = graphQLQuery.queryName();
        C24750yX.A0C(strQueryName);
        C49433No5 c49433No5 = new C49433No5();
        c49433No5.A01 = dataCallbacks;
        ReqContext reqContextA04 = C03H.A04(strQueryName, ReqContextTypeResolver.resolveName("graphql_java"));
        reqContextA04.close();
        c49433No5.A00 = reqContextA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        GraphQLService.Token tokenHandleQuery = this.A00.handleQuery(graphQLQuery, c49433No5, executor);
        C24750yX.A0C(tokenHandleQuery);
        return tokenHandleQuery;
    }
}
