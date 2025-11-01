package com.facebook.graphservice.factory;

import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.serialization.TreeJsonSerializerJNI;
import com.facebook.graphservice.serialization.TreeSerializerJNI;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.jni.HybridData;
import com.google.common.base.Preconditions;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC85023xI;
import p000X.AnonymousClass001;
import p000X.C0DI;
import p000X.C17950lL;
import p000X.C18960nH;
import p000X.C4ZM;
import p000X.C51741Ozj;
import p000X.UB1;

/* loaded from: classes2.dex */
public class GraphQLServiceFactory implements C4ZM {
    public static String TAG;
    public final HybridData mHybridData;

    static {
        C17950lL.loadLibrary("graphservice-jni-factory");
        TAG = "GraphQLServiceFactory";
    }

    public GraphQLServiceFactory(GraphServiceAsset graphServiceAsset) {
        this.mHybridData = initHybridData(graphServiceAsset);
    }

    private native String clientDocIdForQueryNameHash(long j);

    public static native HybridData initHybridData(GraphServiceAsset graphServiceAsset);

    private native long legacyPersistIdForQueryNameHash(long j);

    private native TreeBuilderJNI moveTreeBuilder(TreeBuilderJNI treeBuilderJNI, Class cls, int i);

    private native TreeBuilderJNI newTreeBuilderFromTree(TreeJNI treeJNI, Class cls, int i);

    private native TreeBuilderJNI newTreeBuilderFromType(String str, Class cls, int i, boolean z);

    private native TreeBuilderJNI newUpdateBuilderFromTree(TreeJNI treeJNI, Class cls, int i);

    private native long ossPersistIdForQueryNameHash(long j);

    private native String[] transientParametersForQueryNameHash(long j);

    @Override // p000X.C4ZM
    public String clientDocIdForQuery(String str) {
        return clientDocIdForQueryNameHash(Long.parseLong(C0DI.A00(str).substring(0, 8), 16));
    }

    public String createClientDocIdForQueryNameHash(long j) {
        try {
            return clientDocIdForQueryNameHash(j);
        } catch (NullPointerException e) {
            C18960nH.A0I("GraphQLServiceFactory", "Failed to get client Doc Id, %s", e);
            return null;
        }
    }

    public long getLegacyPersistIdForQueryNameHash(long j) {
        return legacyPersistIdForQueryNameHash(j);
    }

    public String[] getTransientParametersForQueryNameHash(long j) {
        return transientParametersForQueryNameHash(j);
    }

    public UB1 newCopyBuilder(Class cls, int i, Tree tree) {
        Preconditions.checkArgument(AnonymousClass001.A1N(tree.isValidGraphServicesJNIModelWithLogging() ? 1 : 0));
        return newTreeBuilderFromTree((TreeJNI) tree, C51741Ozj.class, 1788857129);
    }

    public TreeBuilderJNI newTreeBuilder(String str) {
        Function0 function0 = AbstractC85023xI.A00;
        return newTreeBuilderFromType(str, TreeBuilderJNI.class, 0, function0 != null ? AnonymousClass001.A1U(function0.invoke()) : false);
    }

    public native TreeJsonSerializerJNI newTreeJsonSerializer();

    public native TreeSerializerJNI newTreeSerializer();

    public UB1 newUpdateBuilder(Class cls, int i, Tree tree) {
        Preconditions.checkArgument(AnonymousClass001.A1N(tree.isValidGraphServicesJNIModelWithLogging() ? 1 : 0));
        return newUpdateBuilderFromTree((TreeJNI) tree, cls, i);
    }

    @Override // p000X.C4ZM
    public String persistIdForQuery(String str) {
        return Long.toString(ossPersistIdForQueryNameHash(Long.parseLong(C0DI.A00(str).substring(0, 8), 16)));
    }

    @Override // p000X.C4ZM
    public String schemaForQuery(String str) {
        return null;
    }

    public GraphQLServiceFactory() {
        this.mHybridData = null;
    }

    public UB1 newTreeBuilder(String str, Class cls, int i) {
        boolean zBooleanValue;
        Function0 function0 = AbstractC85023xI.A00;
        if (function0 != null) {
            zBooleanValue = ((Boolean) function0.invoke()).booleanValue();
        } else {
            zBooleanValue = false;
        }
        return newTreeBuilderFromType(str, cls, i, zBooleanValue);
    }

    public UB1 newTreeBuilder(String str, Class cls, int i, Tree tree) {
        boolean z = true;
        if (!tree.isValidGraphServicesJNIModelWithLogging()) {
            z = false;
        }
        Preconditions.checkArgument(z);
        return newTreeBuilderFromTree((TreeJNI) tree, cls, i);
    }
}
