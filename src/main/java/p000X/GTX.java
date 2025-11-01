package p000X;

import android.content.DialogInterface;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserPersistingState;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableMap;

/* loaded from: classes7.dex */
public final class GTX implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1756$t;
    public final long A00;
    public final Object A01;
    public final boolean A02;

    public GTX(BlockUserFragment blockUserFragment, int i, long j, boolean z) {
        this.f1756$t = i;
        this.A01 = blockUserFragment;
        this.A02 = z;
        this.A00 = j;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C27760D2v c27760D2v;
        String str;
        String str2;
        String str3;
        int i2 = this.f1756$t;
        BlockUserFragment blockUserFragment = (BlockUserFragment) this.A01;
        switch (i2) {
            case 0:
                GTD gtd = blockUserFragment.A0A;
                if (gtd != null) {
                    boolean z = this.A02;
                    c27760D2v = (C27760D2v) C273418w.A0D(gtd.A06);
                    str = z ? "block" : "unblock";
                    str2 = "block_on_facebook_cancelled";
                    C27760D2v.A00(c27760D2v, str2, str);
                    AbstractC93744aC.A0O(blockUserFragment.A0G).flowEndCancel(this.A00, CancelReason.USER_CANCELLED);
                    return;
                }
                str3 = "blockUserPresenter";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 1:
                GTD gtd2 = blockUserFragment.A0A;
                if (gtd2 != null) {
                    boolean z2 = this.A02;
                    long j = this.A00;
                    if (GTD.A0E(gtd2)) {
                        BlockUserPersistingState blockUserPersistingState = gtd2.A0N;
                        str3 = "state";
                        if (blockUserPersistingState != null) {
                            if (blockUserPersistingState.A00() == null) {
                                throw AnonymousClass001.A0O();
                            }
                            C27760D2v.A00((C27760D2v) C273418w.A0D(gtd2.A06), "block_on_facebook_confirmed", z2 ? "block" : "unblock");
                            C31762EsC c31762EsCA01 = GTD.A01(gtd2, z2);
                            User userA04 = GTD.A04(gtd2);
                            C34212GCs c34212GCs = gtd2.A0O;
                            GTD.A07(gtd2, GTD.A03(gtd2, userA04, ImmutableMap.copyOf(AbstractC34294GGw.A00(c31762EsCA01, c34212GCs != null ? c34212GCs.A02 : null, 1))));
                            BlockUserPersistingState blockUserPersistingState2 = gtd2.A0N;
                            if (z2) {
                                if (blockUserPersistingState2 != null) {
                                    String str4 = blockUserPersistingState2.A06;
                                    C24750yX.A0C(str4);
                                    C273418w.A0C(gtd2.A0E).markerStart(30282654);
                                    ((AbstractC32837Fd4) C273418w.A0D(gtd2.A08)).A01(gtd2.A02, c31762EsCA01, new GvT(gtd2, c31762EsCA01.A07, str4, j, true));
                                    GTD.A06(gtd2);
                                }
                            } else if (blockUserPersistingState2 != null) {
                                String str5 = blockUserPersistingState2.A06;
                                C24750yX.A0C(str5);
                                C273418w.A0C(gtd2.A0E).markerStart(30289127);
                                ((AbstractC32837Fd4) C273418w.A0D(gtd2.A08)).A01(gtd2.A02, c31762EsCA01, new GvT(gtd2, c31762EsCA01.A07, str5, j, false));
                            }
                        }
                    } else {
                        AbstractC93744aC.A0O(gtd2.A0L).flowEndFail(j, "no_view", null);
                    }
                    InterfaceC36351HPc interfaceC36351HPc = blockUserFragment.A08;
                    if (interfaceC36351HPc != null) {
                        interfaceC36351HPc.C4E();
                        return;
                    }
                    return;
                }
                str3 = "blockUserPresenter";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 2:
                GTD gtd3 = blockUserFragment.A0A;
                if (gtd3 != null) {
                    boolean z3 = this.A02;
                    c27760D2v = (C27760D2v) C273418w.A0D(gtd3.A06);
                    str = z3 ? "block" : "unblock";
                    str2 = "block_on_messenger_cancelled";
                    C27760D2v.A00(c27760D2v, str2, str);
                    AbstractC93744aC.A0O(blockUserFragment.A0G).flowEndCancel(this.A00, CancelReason.USER_CANCELLED);
                    return;
                }
                str3 = "blockUserPresenter";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            default:
                GTD gtd4 = blockUserFragment.A0A;
                if (gtd4 != null) {
                    gtd4.A0F(this.A02, this.A00);
                    InterfaceC36351HPc interfaceC36351HPc2 = blockUserFragment.A08;
                    if (interfaceC36351HPc2 != null) {
                        interfaceC36351HPc2.CFM();
                        return;
                    }
                    return;
                }
                str3 = "blockUserPresenter";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
        }
    }
}
