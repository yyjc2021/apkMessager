package com.facebook.pando;

import com.facebook.jni.HybridClassBase;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.C20050pB;
import p000X.C24750yX;

/* loaded from: classes3.dex */
public final class TypeModelField$WithJNI extends HybridClassBase {
    public static final Companion Companion = new Companion();
    public Set cachedFieldSet;
    public final String name;
    public final Class treeClass;

    static {
        C20050pB.loadLibrary("pando-graphql-jni");
    }

    public TypeModelField$WithJNI(String str) {
        C24750yX.A0G(str, 1);
        this.name = str;
        this.treeClass = TreeWithGraphQL.class;
    }

    public static final native Set fieldSetForFragmentNameNative(int i, PandoBuildConfigFlatbufferAssetReaderJNI pandoBuildConfigFlatbufferAssetReaderJNI);

    private final native Set fieldSetNative();

    public Set fieldSet() {
        Set set = this.cachedFieldSet;
        if (set != null) {
            return set;
        }
        Set setFieldSetNative = fieldSetNative();
        this.cachedFieldSet = setFieldSetNative;
        return setFieldSetNative;
    }

    public final Set getCachedFieldSet() {
        return this.cachedFieldSet;
    }

    public String getName() {
        return this.name;
    }

    public Class getTreeClass() {
        return this.treeClass;
    }

    public final void setCachedFieldSet(Set set) {
        this.cachedFieldSet = set;
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final Set fieldSetForFragmentNameNative(int i, PandoBuildConfigFlatbufferAssetReaderJNI pandoBuildConfigFlatbufferAssetReaderJNI) {
            return TypeModelField$WithJNI.fieldSetForFragmentNameNative(i, pandoBuildConfigFlatbufferAssetReaderJNI);
        }

        public Companion() {
        }
    }
}
