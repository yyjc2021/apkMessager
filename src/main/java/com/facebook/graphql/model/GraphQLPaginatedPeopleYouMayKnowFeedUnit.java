package com.facebook.graphql.model;

import com.facebook.graphql.modelutil.BaseModelWithTree;
import p000X.C59558TsN;
import p000X.InterfaceC39431ne;
import p000X.InterfaceC60183UCn;
import p000X.U84;

/* loaded from: classes11.dex */
public final class GraphQLPaginatedPeopleYouMayKnowFeedUnit extends BaseModelWithTree implements U84, InterfaceC60183UCn, InterfaceC39431ne {
    public C59558TsN A00;

    public GraphQLPaginatedPeopleYouMayKnowFeedUnit(int i, int[] iArr) {
        super(i, iArr);
        this.A00 = null;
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

    @Override // com.facebook.graphql.modelutil.BaseModel, p000X.HTY, com.facebook.graphservice.tree.TreeJNI, com.facebook.graphservice.interfaces.Tree
    public final String getTypeName() {
        return "PaginatedPeopleYouMayKnowFeedUnit";
    }
}
