package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.callinfo.gen.UserProfile;
import com.facebook.rsys.crypto.gen.CryptoE2eeModel;
import com.facebook.rsys.crypto.gen.CryptoParticipantIdentity;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.CyY */
/* loaded from: classes6.dex */
public final class C27610CyY {
    public FbUserSession A00;
    public C273418w A01;
    public C41681s6 A02;
    public C57162hE A03;
    public C26997Cmz A04;
    public C27052Co3 A05;
    public CYW A06;
    public CYD A07;

    @NeverInline
    public static final void A00(FbUserSession fbUserSession, C27610CyY c27610CyY) {
        C57162hE c57162hE;
        C41681s6 c41681s6 = c27610CyY.A02;
        if (c41681s6 == null || (c57162hE = c27610CyY.A03) == null) {
            return;
        }
        c27610CyY.A07 = null;
        CYD cydA01 = c27610CyY.A01(fbUserSession);
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 1753227300, c57162hE);
        if (eventTrigger != null) {
            eventTrigger.A00(new C26572Cfv(), new Object[]{cydA01});
        }
    }

    public final CYD A01(FbUserSession fbUserSession) {
        Object next;
        String str;
        String str2;
        UserProfile userProfile;
        UserProfile userProfile2;
        CryptoE2eeModel cryptoE2eeModel;
        C24750yX.A0G(fbUserSession, 0);
        CYD cyd = this.A07;
        if (cyd != null) {
            return cyd;
        }
        C273418w.A0G(this.A01);
        C80113nm c80113nmA00 = AbstractC79973nY.A00();
        ArrayList arrayList = (c80113nmA00 == null || (cryptoE2eeModel = (CryptoE2eeModel) AbstractC165607oQ.A0u(c80113nmA00).A00(CryptoE2eeModel.class)) == null) ? null : cryptoE2eeModel.participantIdentities;
        C80113nm c80113nmA002 = AbstractC79973nY.A00();
        List<CallParticipant> listA05 = C8R2.A05(c80113nmA002 != null ? AbstractC165637oT.A0i(c80113nmA002) : null);
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        for (CallParticipant callParticipant : listA05) {
            if (callParticipant.state != 7) {
                String str3 = callParticipant.userId;
                C24750yX.A0B(str3);
                if (!C27761D2w.A00(str3, arrayList).isEmpty()) {
                }
            }
            String str4 = callParticipant.userId;
            C24750yX.A0B(str4);
            String strA0r = AbstractC93744aC.A0r(str4);
            if (strA0r != null) {
                linkedHashSetA1B.add(strA0r);
            }
        }
        if (arrayList != null) {
            LinkedHashSet linkedHashSetA1B2 = AbstractC165607oQ.A1B();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str5 = ((CryptoParticipantIdentity) it.next()).participantId;
                C24750yX.A0B(str5);
                String strA0r2 = AbstractC93744aC.A0r(str5);
                if (strA0r2 != null) {
                    linkedHashSetA1B2.add(strA0r2);
                }
            }
            linkedHashSetA1B.addAll(linkedHashSetA1B2);
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it2 = linkedHashSetA1B.iterator();
        while (it2.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it2);
            C36571hz c36571hz = (C36571hz) C1C7.A05(fbUserSession, 16670);
            Iterator it3 = listA05.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                if (C24750yX.areEqual(((CallParticipant) next).userId, strA0h)) {
                    break;
                }
            }
            CallParticipant callParticipant2 = (CallParticipant) next;
            List listA00 = C27761D2w.A00(strA0h, arrayList);
            C2N6.A07(listA00, "deviceKeys");
            if (callParticipant2 == null || (userProfile2 = callParticipant2.userProfile) == null || (str = userProfile2.firstName) == null) {
                str = strA0h;
            }
            C2N6.A07(str, "firstName");
            C2N6.A07(strA0h, "id");
            if (callParticipant2 == null || (userProfile = callParticipant2.userProfile) == null || (str2 = userProfile.name) == null) {
                str2 = strA0h;
            }
            C2N6.A07(str2, "name");
            C51332Ox c51332OxA0K = c36571hz.A0K(C18N.A0a(strA0h));
            CYW cyw = new CYW();
            C2N6.A07(listA00, "deviceKeys");
            cyw.A04 = listA00;
            C2N6.A07(str, "firstName");
            cyw.A01 = str;
            C2N6.A07(strA0h, "id");
            cyw.A02 = strA0h;
            C2N6.A07(str2, "name");
            cyw.A03 = str2;
            cyw.A00 = c51332OxA0K;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) cyw);
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) C1C4.A01(builder));
        C24750yX.A0C(immutableListCopyOf);
        CYW cyw2 = this.A06;
        if (cyw2 != null && !immutableListCopyOf.contains(cyw2)) {
            Iterator it4 = immutableListCopyOf.iterator();
            Object obj = null;
            boolean z = false;
            Object obj2 = null;
            while (true) {
                if (it4.hasNext()) {
                    Object next2 = it4.next();
                    if (C24750yX.areEqual(((CYW) next2).A02, cyw2.A02)) {
                        if (z) {
                            break;
                        }
                        z = true;
                        obj2 = next2;
                    }
                } else if (z) {
                    obj = obj2;
                }
            }
            this.A06 = (CYW) obj;
        }
        ImmutableList.m410of();
        CYW cyw3 = this.A06;
        CYD cyd2 = new CYD();
        cyd2.A01 = immutableListCopyOf;
        cyd2.A00 = cyw3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A07 = cyd2;
        return cyd2;
    }

    public final void A02(C26997Cmz c26997Cmz) {
        this.A04 = c26997Cmz;
        if (c26997Cmz != null) {
            this.A03 = AbstractC22352AkD.A0Q();
            C27761D2w c27761D2w = (C27761D2w) C273418w.A0D(this.A01);
            C27052Co3 c27052Co3 = this.A05;
            C24750yX.A0G(c27052Co3, 0);
            c27761D2w.A00 = c27052Co3;
            C80113nm c80113nmA00 = AbstractC79973nY.A00();
            c27761D2w.A01 = c80113nmA00 != null ? c80113nmA00.A01(new C187868si(c27052Co3, 11), true) : null;
            return;
        }
        this.A03 = null;
        this.A02 = null;
        C27761D2w c27761D2w2 = (C27761D2w) C273418w.A0D(this.A01);
        c27761D2w2.A00 = null;
        Function0 function0 = c27761D2w2.A01;
        if (function0 != null) {
            function0.invoke();
        }
        c27761D2w2.A01 = null;
    }
}
