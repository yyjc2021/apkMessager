package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.safetywarning.BlockedParticipantAddedDialogFragment;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8I6, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8I6 {
    public static final /* synthetic */ C0K8[] A05 = {new C0R7(C8I6.class, "isEligibleUserInCall", "isEligibleUserInCall()Z", 0), new C0R7(C8I6.class, "isSafetyWarningInterstitialAccepted", "isSafetyWarningInterstitialAccepted()Z", 0), new C0R7(C8I6.class, "isBlockedUserParticipantAdded", "isBlockedUserParticipantAdded()Z", 0)};
    public final FbUserSession A00;
    public final Set A01;
    public final InterfaceC23460v8 A02;
    public final InterfaceC23460v8 A03;
    public final InterfaceC23460v8 A04;

    public C8I6(FbUserSession fbUserSession) {
        final int i = 1;
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = new CopyOnWriteArraySet();
        final int i2 = 0;
        final boolean z = false;
        this.A03 = new AbstractC23450v7(this, z, i2) { // from class: X.8z9

            /* renamed from: $t */
            public final int f593$t;
            public final Object A00;

            {
                this.f593$t = i2;
                this.A00 = this;
            }

            @Override // p000X.AbstractC23450v7
            public void A01(Object obj, Object obj2) {
                int i3 = this.f593$t;
                boolean zA1U = AnonymousClass001.A1U(obj2);
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                if (2 - i3 != 0) {
                    if (zA1U2 != zA1U) {
                        C8I6 c8i6 = (C8I6) this.A00;
                        ((C40561pr) AbstractC29061Hl.A06(c8i6.A00, 68177)).A04(EnumC175668Hv.A0N);
                        Iterator it = c8i6.A01.iterator();
                        while (it.hasNext()) {
                            C8GH c8gh = ((C8GJ) it.next()).A00;
                            if (((C8I6) C273418w.A0D(c8gh.A0a)).A00()) {
                                C175818Im c175818ImA01 = C8GH.A01(c8gh);
                                c175818ImA01.A02 = 9;
                                C175828In.A00(c175818ImA01, c8gh);
                            } else {
                                C8GH.A05(c8gh);
                            }
                        }
                        return;
                    }
                    return;
                }
                if (zA1U2 != zA1U) {
                    C8I6 c8i62 = (C8I6) this.A00;
                    ((C40561pr) AbstractC29061Hl.A06(c8i62.A00, 68177)).A04(EnumC175668Hv.A0N);
                    Iterator it2 = c8i62.A01.iterator();
                    while (it2.hasNext()) {
                        C8GH c8gh2 = ((C8GJ) it2.next()).A00;
                        if (AnonymousClass001.A1U(((C8I6) C273418w.A0D(c8gh2.A0a)).A02.BMe(C8I6.A05[2]))) {
                            C1929098e c1929098e = (C1929098e) C273418w.A0D(c8gh2.A0Z);
                            FbUserSession fbUserSession2 = c8gh2.A06;
                            C24750yX.A0G(fbUserSession2, 0);
                            Bundle bundleA0G = C18N.A0G();
                            BlockedParticipantAddedDialogFragment blockedParticipantAddedDialogFragment = new BlockedParticipantAddedDialogFragment();
                            blockedParticipantAddedDialogFragment.setArguments(bundleA0G);
                            c1929098e.A00 = blockedParticipantAddedDialogFragment;
                            blockedParticipantAddedDialogFragment.A00 = new ADP(fbUserSession2, c1929098e);
                            AbstractC165637oT.A0n().A04(((C191188zH) ((InterfaceC22288Aj8) AbstractC93754aD.A0m(c1929098e.A01, fbUserSession2, 65971))).A01, "SAFETY_WARNING_ELIGIBLE_PARTICIPANT_ADDED_DIALOG_SHOWN", "CALL_UI");
                            ((C8QY) C273418w.A0D(c1929098e.A02)).A00(blockedParticipantAddedDialogFragment, "BlockedParticipantAddedDialogFragment");
                        }
                    }
                }
            }
        };
        this.A04 = new AbstractC23450v7(this, z, i) { // from class: X.8z9

            /* renamed from: $t */
            public final int f593$t;
            public final Object A00;

            {
                this.f593$t = i;
                this.A00 = this;
            }

            @Override // p000X.AbstractC23450v7
            public void A01(Object obj, Object obj2) {
                int i3 = this.f593$t;
                boolean zA1U = AnonymousClass001.A1U(obj2);
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                if (2 - i3 != 0) {
                    if (zA1U2 != zA1U) {
                        C8I6 c8i6 = (C8I6) this.A00;
                        ((C40561pr) AbstractC29061Hl.A06(c8i6.A00, 68177)).A04(EnumC175668Hv.A0N);
                        Iterator it = c8i6.A01.iterator();
                        while (it.hasNext()) {
                            C8GH c8gh = ((C8GJ) it.next()).A00;
                            if (((C8I6) C273418w.A0D(c8gh.A0a)).A00()) {
                                C175818Im c175818ImA01 = C8GH.A01(c8gh);
                                c175818ImA01.A02 = 9;
                                C175828In.A00(c175818ImA01, c8gh);
                            } else {
                                C8GH.A05(c8gh);
                            }
                        }
                        return;
                    }
                    return;
                }
                if (zA1U2 != zA1U) {
                    C8I6 c8i62 = (C8I6) this.A00;
                    ((C40561pr) AbstractC29061Hl.A06(c8i62.A00, 68177)).A04(EnumC175668Hv.A0N);
                    Iterator it2 = c8i62.A01.iterator();
                    while (it2.hasNext()) {
                        C8GH c8gh2 = ((C8GJ) it2.next()).A00;
                        if (AnonymousClass001.A1U(((C8I6) C273418w.A0D(c8gh2.A0a)).A02.BMe(C8I6.A05[2]))) {
                            C1929098e c1929098e = (C1929098e) C273418w.A0D(c8gh2.A0Z);
                            FbUserSession fbUserSession2 = c8gh2.A06;
                            C24750yX.A0G(fbUserSession2, 0);
                            Bundle bundleA0G = C18N.A0G();
                            BlockedParticipantAddedDialogFragment blockedParticipantAddedDialogFragment = new BlockedParticipantAddedDialogFragment();
                            blockedParticipantAddedDialogFragment.setArguments(bundleA0G);
                            c1929098e.A00 = blockedParticipantAddedDialogFragment;
                            blockedParticipantAddedDialogFragment.A00 = new ADP(fbUserSession2, c1929098e);
                            AbstractC165637oT.A0n().A04(((C191188zH) ((InterfaceC22288Aj8) AbstractC93754aD.A0m(c1929098e.A01, fbUserSession2, 65971))).A01, "SAFETY_WARNING_ELIGIBLE_PARTICIPANT_ADDED_DIALOG_SHOWN", "CALL_UI");
                            ((C8QY) C273418w.A0D(c1929098e.A02)).A00(blockedParticipantAddedDialogFragment, "BlockedParticipantAddedDialogFragment");
                        }
                    }
                }
            }
        };
        final int i3 = 2;
        this.A02 = new AbstractC23450v7(this, z, i3) { // from class: X.8z9

            /* renamed from: $t */
            public final int f593$t;
            public final Object A00;

            {
                this.f593$t = i3;
                this.A00 = this;
            }

            @Override // p000X.AbstractC23450v7
            public void A01(Object obj, Object obj2) {
                int i32 = this.f593$t;
                boolean zA1U = AnonymousClass001.A1U(obj2);
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                if (2 - i32 != 0) {
                    if (zA1U2 != zA1U) {
                        C8I6 c8i6 = (C8I6) this.A00;
                        ((C40561pr) AbstractC29061Hl.A06(c8i6.A00, 68177)).A04(EnumC175668Hv.A0N);
                        Iterator it = c8i6.A01.iterator();
                        while (it.hasNext()) {
                            C8GH c8gh = ((C8GJ) it.next()).A00;
                            if (((C8I6) C273418w.A0D(c8gh.A0a)).A00()) {
                                C175818Im c175818ImA01 = C8GH.A01(c8gh);
                                c175818ImA01.A02 = 9;
                                C175828In.A00(c175818ImA01, c8gh);
                            } else {
                                C8GH.A05(c8gh);
                            }
                        }
                        return;
                    }
                    return;
                }
                if (zA1U2 != zA1U) {
                    C8I6 c8i62 = (C8I6) this.A00;
                    ((C40561pr) AbstractC29061Hl.A06(c8i62.A00, 68177)).A04(EnumC175668Hv.A0N);
                    Iterator it2 = c8i62.A01.iterator();
                    while (it2.hasNext()) {
                        C8GH c8gh2 = ((C8GJ) it2.next()).A00;
                        if (AnonymousClass001.A1U(((C8I6) C273418w.A0D(c8gh2.A0a)).A02.BMe(C8I6.A05[2]))) {
                            C1929098e c1929098e = (C1929098e) C273418w.A0D(c8gh2.A0Z);
                            FbUserSession fbUserSession2 = c8gh2.A06;
                            C24750yX.A0G(fbUserSession2, 0);
                            Bundle bundleA0G = C18N.A0G();
                            BlockedParticipantAddedDialogFragment blockedParticipantAddedDialogFragment = new BlockedParticipantAddedDialogFragment();
                            blockedParticipantAddedDialogFragment.setArguments(bundleA0G);
                            c1929098e.A00 = blockedParticipantAddedDialogFragment;
                            blockedParticipantAddedDialogFragment.A00 = new ADP(fbUserSession2, c1929098e);
                            AbstractC165637oT.A0n().A04(((C191188zH) ((InterfaceC22288Aj8) AbstractC93754aD.A0m(c1929098e.A01, fbUserSession2, 65971))).A01, "SAFETY_WARNING_ELIGIBLE_PARTICIPANT_ADDED_DIALOG_SHOWN", "CALL_UI");
                            ((C8QY) C273418w.A0D(c1929098e.A02)).A00(blockedParticipantAddedDialogFragment, "BlockedParticipantAddedDialogFragment");
                        }
                    }
                }
            }
        };
    }

    public boolean A00() {
        InterfaceC23460v8 interfaceC23460v8 = this.A03;
        C0K8[] c0k8Arr = A05;
        return ((Boolean) interfaceC23460v8.BMe(c0k8Arr[0])).booleanValue() && !AnonymousClass001.A1U(this.A04.BMe(c0k8Arr[1]));
    }
}
