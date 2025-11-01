package p000X;

import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.factory.GraphQLServiceFactory;
import com.facebook.graphservice.interfaces.TreeJsonSerializer;
import com.facebook.graphservice.interfaces.TreeSerializer;
import java.util.Map;

/* renamed from: X.2jf */
/* loaded from: classes2.dex */
public final class C58482jf {
    public static final Map A01 = new C06A(1);
    public static final Map A02 = new C06A(1);
    public static final Map A00 = new C06A(1);
    public static final Map A04 = new C06A(1);
    public static final Map A03 = new C06A(1);

    public static synchronized GraphQLServiceFactory A00() {
        GraphQLServiceFactory graphQLServiceFactory;
        String str = GraphServiceAsset.getInstance("fbandroid").mConfig.rootBuildConfigName;
        Map map = A02;
        if (!map.containsKey(str)) {
            map.put(str, A02(str));
        }
        graphQLServiceFactory = (GraphQLServiceFactory) map.get(str);
        if (graphQLServiceFactory == null) {
            AnonymousClass066.A00(graphQLServiceFactory);
            throw C0RU.createAndThrow();
        }
        return graphQLServiceFactory;
    }

    public static synchronized GraphQLServiceFactory A01(String str) {
        GraphQLServiceFactory graphQLServiceFactory;
        String str2 = GraphServiceAsset.getInstance(str).mConfig.rootBuildConfigName;
        Map map = A00;
        if (!map.containsKey(str2)) {
            map.put(str2, A02(str2));
        }
        graphQLServiceFactory = (GraphQLServiceFactory) map.get(str2);
        if (graphQLServiceFactory == null) {
            AnonymousClass066.A00(graphQLServiceFactory);
            throw C0RU.createAndThrow();
        }
        return graphQLServiceFactory;
    }

    public static synchronized GraphQLServiceFactory A02(String str) {
        GraphQLServiceFactory graphQLServiceFactory;
        GraphServiceAsset graphServiceAsset = GraphServiceAsset.getInstance(str);
        String str2 = graphServiceAsset.mConfig.rootBuildConfigName;
        Map map = A01;
        if (!map.containsKey(str2)) {
            map.put(str2, new GraphQLServiceFactory(graphServiceAsset));
        }
        graphQLServiceFactory = (GraphQLServiceFactory) map.get(str2);
        if (graphQLServiceFactory == null) {
            AnonymousClass066.A00(graphQLServiceFactory);
            throw C0RU.createAndThrow();
        }
        return graphQLServiceFactory;
    }

    public static synchronized TreeJsonSerializer A03(String str) {
        TreeJsonSerializer treeJsonSerializer;
        String str2 = GraphServiceAsset.getInstance(str).mConfig.rootBuildConfigName;
        Map map = A03;
        if (!map.containsKey(str2)) {
            map.put(str2, A02(str2).newTreeJsonSerializer());
        }
        treeJsonSerializer = (TreeJsonSerializer) map.get(str2);
        if (treeJsonSerializer == null) {
            AnonymousClass066.A00(treeJsonSerializer);
            throw C0RU.createAndThrow();
        }
        return treeJsonSerializer;
    }

    public static synchronized TreeSerializer A04(String str) {
        TreeSerializer treeSerializer;
        String str2 = GraphServiceAsset.getInstance(str).mConfig.rootBuildConfigName;
        Map map = A04;
        if (!map.containsKey(str2)) {
            map.put(str2, A02(str2).newTreeSerializer());
        }
        treeSerializer = (TreeSerializer) map.get(str2);
        if (treeSerializer == null) {
            AnonymousClass066.A00(treeSerializer);
            throw C0RU.createAndThrow();
        }
        return treeSerializer;
    }
}
