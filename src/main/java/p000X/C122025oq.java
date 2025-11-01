package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.business.inboxads.common.InboxAdsItem;
import com.google.common.collect.ImmutableList;

/* renamed from: X.5oq */
/* loaded from: classes4.dex */
public final class C122025oq {
    public C122015op A00;

    /* JADX WARN: Multi-variable type inference failed */
    public ImmutableList A00() {
        Object obj;
        C122015op c122015op = this.A00;
        if (c122015op != null) {
            ImmutableList immutableList = c122015op.A02;
            if (!immutableList.isEmpty() && immutableList.get(0) != 0) {
                if ((C24750yX.areEqual(((C122005oo) immutableList.get(0)).A00.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerInboxUnitType", -938051216), "MESSENGER_ADS") ? C0RG.A0N : C0RG.A00) == C0RG.A0N && (obj = ((C122005oo) immutableList.get(0)).A01) != null) {
                    return (ImmutableList) obj;
                }
            }
        }
        return InboxAdsItem.A01;
    }
}
