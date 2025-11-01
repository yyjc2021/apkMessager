package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.contacts.picker.SingleTapActionConfig;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.neue.contactpicker.ContactPickerParams;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GfS, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34795GfS implements HMN {
    public final /* synthetic */ C30601EVp A00;

    public C34795GfS(C30601EVp c30601EVp) {
        this.A00 = c30601EVp;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cd  */
    @Override // p000X.HMN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC36419HRz AJL(InterfaceC36267HLt interfaceC36267HLt, Object obj) {
        User userA00;
        boolean z;
        GJC gjcA00;
        EYA eyaA00;
        boolean z2 = false;
        if (obj instanceof User) {
            userA00 = (User) obj;
        } else {
            if (!(obj instanceof PlatformSearchUserData)) {
                if (!(obj instanceof ThreadSummary)) {
                    throw new IllegalArgumentException();
                }
                ThreadSummary threadSummary = (ThreadSummary) obj;
                C30601EVp c30601EVp = this.A00;
                boolean z3 = c30601EVp.A0F.A0F;
                C34078G3q c34078G3q = c30601EVp.A0D;
                FbUserSession fbUserSession = c30601EVp.A03;
                if (z3) {
                    AnonymousClass066.A00(fbUserSession);
                    eyaA00 = C34078G3q.A00(fbUserSession, FOZ.SEARCH_RESULT, c30601EVp.A0F.A02, c34078G3q, threadSummary, EnumC32537FOn.A0D, true);
                } else {
                    AnonymousClass066.A00(fbUserSession);
                    eyaA00 = C34078G3q.A00(fbUserSession, FOZ.SEARCH_RESULT, null, c34078G3q, threadSummary, EnumC32537FOn.A0D, false);
                    ContactPickerParams contactPickerParams = c30601EVp.A0F;
                    if (contactPickerParams.A0E && (contactPickerParams.A0F || !contactPickerParams.A0J)) {
                        z2 = true;
                    }
                    ((AbstractC34804Gfb) eyaA00).A01 = z2;
                }
                if (c30601EVp.A0N.contains(threadSummary.A0i)) {
                    eyaA00.A05 = true;
                }
                return eyaA00;
            }
            this.A00.A0X.get();
            userA00 = FiO.A00((PlatformSearchUserData) obj);
        }
        C30601EVp c30601EVp2 = this.A00;
        if (c30601EVp2.A0F.A0C && c30601EVp2.getContext() != null) {
            if (AbstractC57752iI.A00(userA00.A17, ECH.A0h().A17)) {
                return null;
            }
        }
        ContactPickerParams contactPickerParams2 = c30601EVp2.A0F;
        if (!contactPickerParams2.A0F) {
            if (!contactPickerParams2.A0K) {
                ThreadKey threadKeyA01 = C30601EVp.A01(c30601EVp2, userA00);
                ImmutableList immutableList = c30601EVp2.A0F.A07;
                if (immutableList != null && !immutableList.isEmpty() && c30601EVp2.A0F.A07.contains(threadKeyA01)) {
                    AnonymousClass066.A00(c30601EVp2.A03);
                    gjcA00 = GJC.A00(EnumC32524FOa.SEARCH_RESULT, EnumC32537FOn.A0B, userA00, C0RG.A0C);
                }
            }
            AnonymousClass066.A00(c30601EVp2.A03);
            EnumC32524FOa enumC32524FOa = EnumC32524FOa.SEARCH_RESULT;
            EnumC32537FOn enumC32537FOn = EnumC32537FOn.A0B;
            if (!c30601EVp2.A0N.contains(C30601EVp.A01(c30601EVp2, userA00))) {
                z = c30601EVp2.A0O.contains(userA00.A0n);
            }
            GJC gjc = new GJC();
            gjc.A03 = userA00;
            gjc.A04 = C0RG.A0N;
            gjc.A00 = enumC32524FOa;
            gjc.A02 = enumC32537FOn;
            gjc.A09 = true;
            gjc.A0B = z;
            gjc.A04 = C0RG.A0C;
            EYC eyc = new EYC(gjc);
            ContactPickerParams contactPickerParams3 = c30601EVp2.A0F;
            if (contactPickerParams3.A0E && (contactPickerParams3.A0F || !contactPickerParams3.A0J)) {
                z2 = true;
            }
            ((AbstractC34804Gfb) eyc).A01 = z2;
            return eyc;
        }
        if (!c30601EVp2.A0N.contains(C30601EVp.A01(c30601EVp2, userA00))) {
            boolean z4 = c30601EVp2.A0O.contains(userA00.A0n);
            AnonymousClass066.A00(c30601EVp2.A03);
            EnumC32524FOa enumC32524FOa2 = EnumC32524FOa.SEARCH_RESULT;
            EnumC32537FOn enumC32537FOn2 = EnumC32537FOn.A0B;
            SingleTapActionConfig singleTapActionConfig = c30601EVp2.A0F.A02;
            boolean z5 = !z4;
            gjcA00 = GJC.A00(enumC32524FOa2, enumC32537FOn2, userA00, C0RG.A0C);
            gjcA00.A04 = C0RG.A0u;
            gjcA00.A09 = false;
            gjcA00.A0B = !z5;
            gjcA00.A0A = z5;
            gjcA00.A01 = singleTapActionConfig;
        }
        return new EYC(gjcA00);
    }
}
