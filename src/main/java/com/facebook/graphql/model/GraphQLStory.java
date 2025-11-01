package com.facebook.graphql.model;

import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import p000X.C56521SCc;
import p000X.C56524SCg;
import p000X.C59558TsN;
import p000X.InterfaceC39431ne;
import p000X.InterfaceC60183UCn;
import p000X.U84;

/* loaded from: classes11.dex */
public final class GraphQLStory extends BaseModelWithTree implements U84, InterfaceC60183UCn, InterfaceC39431ne {
    public C59558TsN A00;

    public GraphQLStory(int i, int[] iArr) {
        super(i, iArr);
        this.A00 = null;
    }

    public final GraphQLFeedback A0W() {
        return (GraphQLFeedback) A0M(GraphQLFeedback.class, -191501435, -1096498488);
    }

    public final C56521SCc A0X() {
        return (C56521SCc) A0M(C56521SCc.class, 3707, -857105319);
    }

    public final ImmutableList A0Y() {
        return A0N(-738997328, GraphQLStoryAttachment.class, 23431254);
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
        return "Story";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.graphql.modelutil.BaseModel, com.facebook.graphservice.tree.TreeJNI
    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(GraphQLStory.class);
        stringHelper.add("id", A0S());
        stringHelper.add("cache_id", A0T(-433489160));
        stringHelper.add("legacy_api_story_id", A0T(-291507744));
        stringHelper.add("fetchTimeMs", A0G(571038893));
        stringHelper.add("local_story_visibility", A0T(494463728));
        stringHelper.add("local_last_negative_feedback_action_type", A0T(1949247774));
        stringHelper.add("creation_time", A0G(1932333101));
        BaseModelWithTree baseModelWithTreeA0J = A0J(110371416);
        if (baseModelWithTreeA0J != null) {
            stringHelper.add("title.text", baseModelWithTreeA0J.A0T(3556653));
        }
        ImmutableList immutableListA0N = A0N(-1422944994, C56524SCg.class, 482887193);
        if (!immutableListA0N.isEmpty()) {
            stringHelper.add("actors[0].name", ((BaseModelWithTree) immutableListA0N.get(0)).A0R());
        }
        BaseModelWithTree baseModelWithTreeA0J2 = A0J(954925063);
        if (baseModelWithTreeA0J2 != null) {
            stringHelper.add("message.text", baseModelWithTreeA0J2.A0T(3556653));
        }
        BaseModelWithTree baseModelWithTreeA0J3 = A0J(-1857640538);
        if (baseModelWithTreeA0J3 != null) {
            stringHelper.add("summary.text", baseModelWithTreeA0J3.A0T(3556653));
        }
        ImmutableList immutableListA0Y = A0Y();
        if (!immutableListA0Y.isEmpty()) {
            stringHelper.add("attachments[0].title:", ((GraphQLStoryAttachment) immutableListA0Y.get(0)).A0X());
        }
        String strA0T = A0T(33847702);
        if (strA0T != null) {
            stringHelper.add("hideable_token", strA0T);
        }
        return stringHelper.toString();
    }
}
