package com.facebook.messaging.threadlist.plugins.core.threadsnippet.lastmessage;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.user.model.UserKey;
import java.util.regex.Matcher;
import p000X.AbstractC18130li;
import p000X.AbstractC272018e;
import p000X.AbstractC54412bf;
import p000X.AnonymousClass016;
import p000X.C0CQ;
import p000X.C0DK;
import p000X.C0K4;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2IH;
import p000X.C2P5;
import p000X.C2UI;
import p000X.C36611i3;
import p000X.C54182bI;
import p000X.C54212bL;
import p000X.C57152hC;
import p000X.C61812rB;
import p000X.InterfaceC77103i2;

/* loaded from: classes2.dex */
public final class LastMessageSnippetImpl {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C0K4 A04;

    public LastMessageSnippetImpl(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A04 = AnonymousClass016.A01(new C61812rB(this, 33));
        this.A03 = C273518x.A00(66287);
        this.A02 = C273518x.A00(67425);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0023  */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.3i2] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.text.Spannable, android.text.SpannableStringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2UI A00(ThreadSummary threadSummary) throws Resources.NotFoundException {
        boolean z;
        String str;
        C24750yX.A0G(threadSummary, 0);
        Context context = this.A00;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C2IH.A06.textSizeResId);
        String str2 = threadSummary.A1i;
        if (str2 != null) {
            z = str2.length() == 0;
        }
        boolean z2 = !z;
        if (z) {
            str2 = threadSummary.A21;
        }
        ParticipantInfo participantInfo = threadSummary.A0e;
        boolean z3 = false;
        if (participantInfo != null) {
            ThreadKey threadKey = threadSummary.A0i;
            C24750yX.A0C(threadKey);
            if (!ThreadKey.A0c(threadKey) && !((C54182bI) this.A02.A00.get()).A00(threadKey)) {
                UserKey userKeyA0R = ThreadKey.A0R(threadKey);
                if (!ThreadKey.A0q(threadKey) || !C24750yX.areEqual(participantInfo.A0G, userKeyA0R)) {
                    if (z2) {
                        C57152hC c57152hC = InterfaceC77103i2.A00;
                        if (C24750yX.areEqual(C57152hC.A00, str2)) {
                            z3 = true;
                        }
                    }
                }
            }
        }
        if (str2 != null) {
            ThreadKey threadKey2 = threadSummary.A0i;
            if (!(threadKey2.A1H() && str2.equals(StrictModeDI.empty) && !z3) && (!z || participantInfo != null || ((C54182bI) this.A02.A00.get()).A00(threadKey2) || ThreadKey.A0Y(threadKey2) || C2P5.A0C(threadSummary))) {
                String string = new C54212bL(context, null, null, -1, -1, -1, -1, 1, -1, true, false, false, true, false, false, true).A01(str2).toString();
                Matcher matcher = AbstractC54412bf.A00.matcher(string);
                if (matcher.find()) {
                    string = matcher.replaceAll(" ");
                }
                Resources resources = context.getResources();
                C24750yX.A0C(resources);
                C0DK c0dk = new C0DK(resources);
                if (z3) {
                    if (participantInfo == null) {
                        throw C18N.A0j();
                    }
                    string = context.getResources().getString(2132034195, C24750yX.areEqual(participantInfo.A0G, AbstractC272018e.A05(66272)) ? context.getResources().getString(2132034196) : ((C36611i3) this.A04.getValue()).A09(participantInfo, threadKey2), string);
                }
                if (string != null) {
                    int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72622889043559609L);
                    if (string.length() > iAxI) {
                        int iA05 = AbstractC18130li.A05(string, ' ', iAxI);
                        if (iA05 != -1) {
                            iAxI = iA05;
                        }
                        string = C0CQ.A02(string, iAxI);
                    }
                } else {
                    string = null;
                }
                c0dk.A03(string);
                ?? spannableStringBuilder = new SpannableStringBuilder(c0dk.A00());
                ((InterfaceC77103i2) this.A03.A00.get()).A7c(spannableStringBuilder, dimensionPixelSize);
                str = spannableStringBuilder;
            } else {
                str = "";
            }
        }
        String str3 = str;
        if (str3.length() > 0) {
            return new C2UI(str3);
        }
        return null;
    }
}
