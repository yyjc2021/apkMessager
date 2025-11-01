package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.messaging.creatormessaging.nux.creator.bottomsheet.MessageInitiationNuxBottomsheet;
import com.facebook.messaging.creatormessaging.nux.receiver.bottomsheet.CreatorMessagingRequestNuxBottomsheet;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.8yZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C190788yZ implements InterfaceC36287HMn {

    /* renamed from: $t */
    public final int f586$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C190788yZ(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f586$t = i;
        this.A01 = obj3;
        this.A03 = obj4;
        this.A00 = obj;
        this.A02 = obj2;
    }

    @Override // p000X.InterfaceC36287HMn
    public final void CQJ(ThreadSummary threadSummary) {
        C48c c48cPutBoolean;
        ThreadParticipant threadParticipantA02;
        String str;
        Long lA0g;
        Capabilities capabilities;
        String str2;
        ParticipantInfo participantInfo;
        switch (this.f586$t) {
            case 0:
                if (threadSummary != null) {
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                    if (C18P.A1O() && (threadParticipantA02 = C2P5.A02(threadSummary)) != null && (str = threadParticipantA02.A05.A0G.f3830id) != null && (lA0g = AbstractC18180ln.A0g(str)) != null) {
                        C2LD c2ldA01 = threadParticipantA02.A01();
                        C24750yX.A0C(c2ldA01);
                        if (c2ldA01 == C2LD.A0L || AbstractC69413Fq.A00.contains(c2ldA01)) {
                            C206259qO.A00((C206259qO) AbstractC29061Hl.A06(anonymousClass473, 68381), c2ldA01.mValue, lA0g);
                        }
                    }
                    C141766k9 c141766k9 = (C141766k9) this.A03;
                    C0X0 c0x0 = (C0X0) this.A02;
                    C0M4 c0m4 = c141766k9.A01.A00;
                    FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                    C28051Cd c28051Cd = C1DM.A0F;
                    if (fbSharedPreferencesA0R.Ac7(c28051Cd, false)) {
                        return;
                    }
                    c141766k9.A00 = true;
                    if (C273418w.A0K(c141766k9.A02)) {
                        ThreadParticipant threadParticipantA022 = C2P5.A02(threadSummary);
                        if ((threadParticipantA022 != null ? threadParticipantA022.A01() : null) == C2LD.A01 && c141766k9.A00) {
                            new MessageInitiationNuxBottomsheet().A0x(c0x0, "MessageInitiationOmnipickerNuxBottomsheet");
                            C18N.A1I(C18P.A0W().edit(), c28051Cd, true);
                            c48cPutBoolean = C18P.A0U(c0m4).putBoolean(c28051Cd, true);
                            break;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
            case 1:
                C141756k8 c141756k8 = (C141756k8) this.A03;
                if (threadSummary == null || (capabilities = threadSummary.A13) == null || !capabilities.A00(21) || C273418w.A0K(c141756k8.A02) || !ThreadKey.A0q(threadSummary.A0i)) {
                    return;
                }
                ThreadParticipant threadParticipantA023 = C2P5.A02(threadSummary);
                if (((threadParticipantA023 == null || (participantInfo = threadParticipantA023.A05) == null) ? null : participantInfo.A08) == C1CR.A08) {
                    C0X0 c0x02 = (C0X0) this.A02;
                    EnumC28011By enumC28011By = threadSummary.A0c;
                    if (c141756k8.A00) {
                        CHG chg = MigBottomSheetDialogFragment.A00;
                        Bundle bundleA0G = C18N.A0G();
                        if (enumC28011By == null || (str2 = enumC28011By.dbName) == null) {
                            str2 = "";
                        }
                        bundleA0G.putString("arg_folder_name", str2);
                        CreatorMessagingRequestNuxBottomsheet creatorMessagingRequestNuxBottomsheet = new CreatorMessagingRequestNuxBottomsheet();
                        creatorMessagingRequestNuxBottomsheet.setArguments(bundleA0G);
                        creatorMessagingRequestNuxBottomsheet.A0x(c0x02, "CreatorMessagingRequestNuxBottomsheet");
                        c48cPutBoolean = C273418w.A0A(c141756k8.A01).putBoolean(C1DM.A0G, true);
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
            default:
                if (threadSummary != null) {
                    ((MXF) this.A03).A00((Context) this.A00, threadSummary, (Integer) this.A02);
                    return;
                }
                return;
        }
        c48cPutBoolean.commit();
    }
}
