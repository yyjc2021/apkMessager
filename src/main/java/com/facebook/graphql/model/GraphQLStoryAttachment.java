package com.facebook.graphql.model;

import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import p000X.C56522SCd;
import p000X.C59558TsN;
import p000X.C6GL;
import p000X.InterfaceC39431ne;
import p000X.SCM;
import p000X.U84;

/* loaded from: classes11.dex */
public final class GraphQLStoryAttachment extends BaseModelWithTree implements U84, InterfaceC39431ne {
    public C59558TsN A00;

    public GraphQLStoryAttachment(int i, int[] iArr) {
        super(i, iArr);
        this.A00 = null;
    }

    public static SCM A00() {
        SCM scm = new SCM(null, 23431254);
        scm.A00 = null;
        return scm;
    }

    public final GraphQLTextWithEntities A0W() {
        return (GraphQLTextWithEntities) A0J(-1724546052);
    }

    public final GraphQLTextWithEntities A0X() {
        return (GraphQLTextWithEntities) A0J(281035123);
    }

    public final C56522SCd A0Y() {
        return (C56522SCd) A0M(C56522SCd.class, 103772132, 995505444);
    }

    public final ImmutableList A0Z() {
        return A0O(C6GL.A1K, 139866732);
    }

    @Override // p000X.U84
    public C59558TsN B7z() {
        C59558TsN c59558TsN = this.A00;
        if (c59558TsN != null) {
            return c59558TsN;
        }
        C59558TsN c59558TsN2 = new C59558TsN();
        this.A00 = c59558TsN2;
        return c59558TsN2;
    }

    @Override // com.facebook.graphservice.tree.TreeJNI
    public boolean equals(Object obj) {
        if (!(obj instanceof GraphQLStoryAttachment)) {
            return false;
        }
        BaseModelWithTree baseModelWithTree = (BaseModelWithTree) obj;
        if (this == baseModelWithTree) {
            return true;
        }
        String strA0T = A0T(-1384375507);
        if (strA0T != null) {
            return Objects.equal(strA0T, baseModelWithTree.A0T(-1384375507));
        }
        return false;
    }

    @Override // com.facebook.graphql.modelutil.BaseModel, p000X.HTY, com.facebook.graphservice.tree.TreeJNI, com.facebook.graphservice.interfaces.Tree
    public final String getTypeName() {
        return "StoryAttachment";
    }

    @Override // com.facebook.graphservice.tree.TreeJNI
    public int hashCode() {
        return System.identityHashCode(this);
    }
}
