package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.GraphQLConsistency;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.p016fb.GraphQLConsistencyJNI;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* renamed from: X.565 */
/* loaded from: classes4.dex */
public final class AnonymousClass565 {
    public InterfaceC76673fl A00;
    public final C0M4 A03 = new C271918d((InterfaceC76673fl) null, 98731);
    public final C0M4 A01 = new C271818c(16661);
    public final C0M4 A02 = new C271818c(49617);

    public AnonymousClass565(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    public static GraphQLConsistencyJNI A00(AnonymousClass565 anonymousClass565, C4FP c4fp, C84783ws c84783ws, AnonymousClass473 anonymousClass473) {
        String str = c84783ws.A07;
        if (str != null) {
            return anonymousClass473 == null ? ((C99584kx) anonymousClass565.A03.get()).A00(c4fp, str) : ((C1PV) C1C7.A03(anonymousClass565.A00, anonymousClass473, 131223)).A02(str, true);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ListenableFuture A01(FbUserSession fbUserSession, AnonymousClass565 anonymousClass565, InterfaceC39441nf interfaceC39441nf, C1081455w c1081455w) {
        if (interfaceC39441nf != null) {
            if (interfaceC39441nf instanceof Tree) {
                Tree tree = (Tree) interfaceC39441nf;
                C99824lL c99824lLA01 = c1081455w.A01();
                C84783ws c84783ws = c99824lLA01.A0N;
                String str = c84783ws.A08;
                if (tree != null) {
                    GraphQLConsistencyJNI graphQLConsistencyJNIA00 = A00(anonymousClass565, c99824lLA01, c84783ws, fbUserSession);
                    if (((TreeJNI) tree).hasPrimaryKey()) {
                        GraphQLConsistency.MutationPublisherRequest mutationPublisherRequest = new GraphQLConsistency.MutationPublisherRequest();
                        mutationPublisherRequest.mutationName = str;
                        ((C35261ff) anonymousClass565.A01.get()).A00(AbstractC10760Rg.A0Z("optimistic_publish_apply_", str));
                        if (((AbstractC1081355v) c1081455w).A00 <= 0) {
                            if (graphQLConsistencyJNIA00 != null) {
                                return graphQLConsistencyJNIA00.applyOptimistic(tree, (Tree) null, mutationPublisherRequest);
                            }
                            C18960nH.A0O("GraphServiceMutationAdapter", "Publishing optimistic model for %s that cannot be rolled back due to no primary key", str);
                            ((C35261ff) anonymousClass565.A01.get()).A00(AbstractC10760Rg.A0Z("optimistic_publish_", str));
                            if (graphQLConsistencyJNIA00 != null) {
                                graphQLConsistencyJNIA00.publish(tree);
                                return null;
                            }
                        }
                    } else {
                        C18960nH.A0O("GraphServiceMutationAdapter", "Publishing optimistic model for %s that cannot be rolled back due to no primary key", str);
                        ((C35261ff) anonymousClass565.A01.get()).A00(AbstractC10760Rg.A0Z("optimistic_publish_", str));
                        if (graphQLConsistencyJNIA00 != null) {
                        }
                    }
                }
            } else {
                String str2 = c1081455w.A01().A0N.A08;
                ((C35261ff) anonymousClass565.A01.get()).A00(AbstractC10760Rg.A0Z("optimistic_publish_skip_tree_", str2));
                C18960nH.A0O("GraphServiceMutationAdapter", "Can't publish optimistic model for %s because it has no Tree model", str2);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ListenableFuture A02(FbUserSession fbUserSession, AnonymousClass565 anonymousClass565, InterfaceC161427h6 interfaceC161427h6, C1081455w c1081455w) {
        if (interfaceC161427h6 instanceof UB1) {
            UB1 ub1 = (UB1) interfaceC161427h6;
            if (ub1 != null) {
                C99824lL c99824lLA01 = c1081455w.A01();
                C84783ws c84783ws = c99824lLA01.A0N;
                String str = c84783ws.A08;
                GraphQLConsistencyJNI graphQLConsistencyJNIA00 = A00(anonymousClass565, c99824lLA01, c84783ws, fbUserSession);
                if (((TreeBuilderJNI) ub1).hasPrimaryKey()) {
                    GraphQLConsistency.MutationPublisherRequest mutationPublisherRequest = new GraphQLConsistency.MutationPublisherRequest();
                    mutationPublisherRequest.mutationName = str;
                    ((C35261ff) anonymousClass565.A01.get()).A00(AbstractC10760Rg.A0Z("optimistic_publish_apply_", str));
                    if (((AbstractC1081355v) c1081455w).A00 <= 0) {
                        if (graphQLConsistencyJNIA00 != null) {
                            return graphQLConsistencyJNIA00.applyOptimisticBuilder(ub1, (Tree) null, mutationPublisherRequest);
                        }
                        C18960nH.A0O("GraphServiceMutationAdapter", "Publishing optimistic builder for %s that cannot be rolled back due to no primary key", str);
                        ((C35261ff) anonymousClass565.A01.get()).A00(AbstractC10760Rg.A0Z("optimistic_publish_", str));
                        if (graphQLConsistencyJNIA00 != null) {
                            graphQLConsistencyJNIA00.publishBuilder(ub1);
                            return null;
                        }
                    }
                } else {
                    C18960nH.A0O("GraphServiceMutationAdapter", "Publishing optimistic builder for %s that cannot be rolled back due to no primary key", str);
                    ((C35261ff) anonymousClass565.A01.get()).A00(AbstractC10760Rg.A0Z("optimistic_publish_", str));
                    if (graphQLConsistencyJNIA00 != null) {
                    }
                }
            }
        } else {
            String str2 = c1081455w.A01().A0N.A08;
            ((C35261ff) anonymousClass565.A01.get()).A00(AbstractC10760Rg.A0Z("optimistic_publish_skip_tree_", str2));
            C18960nH.A0O("GraphServiceMutationAdapter", "Can't publish optimistic builder for %s because it has no Tree model", str2);
        }
        return null;
    }

    public static void A03(ListenableFuture listenableFuture) {
        if (listenableFuture != null) {
            try {
                GraphQLConsistencyJNI.MutationHandle mutationHandle = (GraphQLConsistencyJNI.MutationHandle) listenableFuture.get();
                if (mutationHandle != null) {
                    mutationHandle.commit();
                }
            } catch (InterruptedException | ExecutionException e) {
                C18960nH.A0Q("GraphServiceMutationAdapter", e, "Error committing optimistic model");
            }
        }
    }

    public static void A04(ListenableFuture listenableFuture) {
        if (listenableFuture != null) {
            try {
                GraphQLConsistencyJNI.MutationHandle mutationHandle = (GraphQLConsistencyJNI.MutationHandle) listenableFuture.get();
                if (mutationHandle != null) {
                    mutationHandle.rollback();
                }
            } catch (InterruptedException | ExecutionException e) {
                C18960nH.A0Q("GraphServiceMutationAdapter", e, "Error rolling back optimistic model");
            }
        }
    }
}
