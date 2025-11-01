package p000X;

import com.facebook.messaging.communitymessaging.plugins.communitydeprecationnotice.communitydeprecationnoticeitemsupplier.CommunityDeprecationNoticeItemSupplierImplementation;

/* loaded from: classes11.dex */
public final class Tf5 implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f3363$t;
    public final Object A00;

    public Tf5(Object obj, int i) {
        this.f3363$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00aa  */
    @Override // p000X.InterfaceC162207iM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        HT4 ht4A0J;
        C194199El c194199El;
        C9HF c9hfA00;
        Object obj;
        Object obj2;
        String strA0t;
        switch (this.f3363$t) {
            case 0:
                C4LW c4lw = (C4LW) this.A00;
                C24750yX.A0K(interfaceC50532OXf, "null cannot be cast to non-null type com.facebook.graphql.executor.GraphQLResult<@[FlexibleNullability] com.facebook.messaging.communitymessaging.adminonboarding.adminsuggestedactions.graphql.CommunityOnboardingTasksQueryResponse?>");
                c4lw.onSuccess(interfaceC50532OXf);
                break;
            case 1:
                CommunityDeprecationNoticeItemSupplierImplementation communityDeprecationNoticeItemSupplierImplementation = (CommunityDeprecationNoticeItemSupplierImplementation) this.A00;
                C24750yX.A0K(interfaceC50532OXf, "null cannot be cast to non-null type com.facebook.graphql.executor.GraphQLResult<com.facebook.messaging.communitymessaging.adminonboarding.adminsuggestedactions.graphql.CommunityOnboardingTasksQueryResponse>");
                HT4 ht4 = (HT4) ((AbstractC1519679d) interfaceC50532OXf).A03;
                if (ht4 != null && (ht4A0J = C18N.A0J(ht4, SDG.class, -847746627, -1560837157)) != null && (c194199El = (C194199El) ht4A0J.A0M(-810921363, C194199El.class, -1278715211)) != null && (c9hfA00 = AbstractC202319il.A00(c194199El)) != null && !C24750yX.areEqual(communityDeprecationNoticeItemSupplierImplementation.A05.getAndSet(c9hfA00), c9hfA00)) {
                    communityDeprecationNoticeItemSupplierImplementation.A04.A00("COMMUNITY_DEPRECATION_NOTICE", "onSubscribe");
                    break;
                }
                break;
            default:
                Integer num = null;
                if (interfaceC50532OXf != null && (obj = (UDE) interfaceC50532OXf.BAr()) != null && (obj2 = (UDD) ((HT4) obj).A0L(2082487907, C56543SDh.class, 1960325009)) != null) {
                    HT4 ht42 = (HT4) obj2;
                    if (ht42.A0t(-879111746) != null && ht42.A0t(756285279) != null) {
                        Object obj3 = (UDC) ht42.A0L(-940301979, C56542SDg.class, -1317476453);
                        C27597CyI c27597CyI = (C27597CyI) this.A00;
                        String strA0t2 = ht42.A0t(756285279);
                        if (strA0t2 == null) {
                            strA0t2 = "";
                        }
                        String strA0t3 = ht42.A0t(-879111746);
                        String str = strA0t3 != null ? strA0t3 : "";
                        String strA0t4 = ht42.A0t(-768546338);
                        if (obj3 != null) {
                            HT4 ht43 = (HT4) obj3;
                            strA0t = ht43.A0t(-1077981273);
                            Enum enumA0h = ht43.A0h(EnumC56813SWv.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 436389203);
                            if (enumA0h != null) {
                                if (enumA0h == EnumC56813SWv.DEFERRED) {
                                    num = C0RG.A0Y;
                                } else if (enumA0h == EnumC56813SWv.IMMEDIATE_AND_CHARGE_FULL_PRICE) {
                                    num = C0RG.A0j;
                                } else if (enumA0h == EnumC56813SWv.IMMEDIATE_SWITCH_WITH_PRORATED_CHARGE) {
                                    num = C0RG.A0C;
                                } else if (enumA0h == EnumC56813SWv.IMMEDIATE_SWITCH_WITH_PRORATED_REFUNDS) {
                                    num = C0RG.A00;
                                } else if (enumA0h == EnumC56813SWv.IMMEDIATE_WITHOUT_PRORATION) {
                                    num = C0RG.A0N;
                                } else if (enumA0h == EnumC56813SWv.IMMEDIATE_SWITCH_WITH_TIME_PRORATION) {
                                    num = C0RG.A01;
                                }
                            }
                        } else {
                            strA0t = null;
                        }
                        c27597CyI.A00(num, strA0t2, str, strA0t4, strA0t, ht42.A0t(-213741368), null);
                        break;
                    } else {
                        ((C27597CyI) this.A00).A01(ECF.A1I("Wrong GraphQL response"));
                        break;
                    }
                } else {
                    ((C27597CyI) this.A00).A01(ECF.A1I(ECE.A00(105)));
                    break;
                }
                break;
        }
    }
}
