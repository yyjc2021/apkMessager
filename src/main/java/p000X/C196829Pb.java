package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.MessengerCallLogProperties;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.9Pb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196829Pb extends AbstractC63432tz {
    public static final C273418w A05 = C273518x.A00(16618);
    public static final C273418w A06 = C273518x.A00(16658);

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22305AjS A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C208089uI A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    public C196829Pb() {
        super("OneToOneCallAdminMsgXMAComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1911683650) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            C24750yX.A0G(c41681s6, 0);
            C41804Jnv c41804Jnv = new C41804Jnv(c41681s6.A0C);
            c41804Jnv.A03(2132019652);
            c41804Jnv.A02(2132019651);
            c41804Jnv.A04(A6r.A00, 2132019650);
            c41804Jnv.A01();
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00cb, code lost:
    
        if (r13.length() == 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00cd, code lost:
    
        r14 = ((p000X.C48332Ba) p000X.AbstractC93754aD.A0m(r3.A01, r7, 65744)).A00(p000X.C18N.A0a(r13));
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e0, code lost:
    
        if (r14 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e2, code lost:
    
        r0 = r13.equals(java.lang.String.valueOf(r5.A05));
        r13 = r4.getResources();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00f0, code lost:
    
        if (r0 == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00f2, code lost:
    
        r1 = 2132018568;
        r0 = new java.lang.Object[]{r12};
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00f9, code lost:
    
        r14 = r13.getString(r1, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00fd, code lost:
    
        if (r14 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0103, code lost:
    
        if (r14.length() == 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0112, code lost:
    
        if (p000X.C18N.A1X(p000X.C1CO.A08(), 36314837546050397L) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01e9, code lost:
    
        r1 = 2132018567;
        r0 = new java.lang.Object[]{r12, r14.A0a.firstName};
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01fa  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        String strA0t;
        boolean z;
        boolean z2;
        int i;
        String str;
        ImmutableList immutableListM411of;
        String str2;
        ImmutableMap immutableMapA03;
        String strA0j;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A04;
        Object obj = this.A01;
        C208089uI c208089uI = this.A03;
        ThreadKey threadKey = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, fbUserSession, migColorScheme, obj, c208089uI);
        Context context = c41681s6.A0C;
        C1930098s c1930098s = (C1930098s) AbstractC165607oQ.A13(context, 69498);
        C271918d c271918dA00 = C271918d.A00(67836);
        C208569vd c208569vd = (C208569vd) AbstractC272018e.A05(69497);
        C271918d c271918dA002 = C271918d.A00(67833);
        C2VJ c2vj = (C2VJ) C28231Dh.A01(context, 68519);
        AnonymousClass837 anonymousClass837A05 = AnonymousClass835.A05(c41681s6);
        anonymousClass837A05.A2R(migColorScheme);
        String strA0q = ((HT4) obj).A0q();
        AnonymousClass835 anonymousClass835 = anonymousClass837A05.A01;
        anonymousClass835.A0P = strA0q;
        c208569vd.A00();
        boolean z3 = c208089uI.A05;
        boolean z4 = !z3;
        anonymousClass835.A0D = (z4 && c208089uI.A06) ? C29V.A06 : C29V.A09;
        if (z3) {
            long j = c208089uI.A00;
            if (j > 0) {
                strA0t = AbstractC165617oR.A0t(context.getResources(), C1930098s.A00(C18N.A0F(context), j), C2VJ.A01((C2VJ) c1930098s.A00.get(), c208089uI.A01, true), 2132021878);
                C24750yX.A0C(strA0t);
                if (threadKey != null && threadKey.A06 == C2M9.A0M && (str2 = c208089uI.A02) != null && (immutableMapA03 = MessengerCallLogProperties.A03(str2)) != null) {
                    Iterator it = immutableMapA03.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            strA0j = "";
                            break;
                        }
                        Map.Entry entryA13 = AnonymousClass001.A13(it);
                        strA0j = AnonymousClass001.A0j(entryA13);
                        if (C24750yX.areEqual(entryA13.getValue(), "1348564698517390")) {
                            if (strA0j != null) {
                                break;
                            }
                        }
                    }
                }
            } else {
                long j2 = c208089uI.A01;
                if (j2 > 0) {
                    String strA01 = C2VJ.A01(c2vj, j2, true);
                    strA0t = strA01;
                } else {
                    strA0t = null;
                }
            }
        }
        anonymousClass835.A0O = strA0t;
        c208569vd.A00();
        anonymousClass835.A0C = (z4 && c208089uI.A06) ? C29V.A06 : C29V.A0B;
        c208569vd.A00();
        anonymousClass835.A0F = null;
        c208569vd.A00();
        C125315v5 c125315v5 = (C125315v5) c271918dA00.get();
        C120015lE c120015lE = (C120015lE) c271918dA002.get();
        boolean zA1U = AnonymousClass001.A1U(AbstractC93744aC.A0f(c1930098s.A01, 66155));
        if (c208089uI.A04.length() == 0 || !c208089uI.A06) {
            z = false;
        } else {
            z = true;
            if (!zA1U) {
            }
        }
        boolean zA1U2 = AnonymousClass001.A1U(AbstractC93744aC.A0f(c1930098s.A01, 66155));
        if (c208089uI.A03.length() == 0 || c208089uI.A06) {
            z2 = false;
        } else {
            z2 = true;
            if (!zA1U2) {
            }
        }
        if (z) {
            i = 2132035419;
        } else {
            if (!z2) {
                immutableListM411of = null;
                anonymousClass835.A0V = immutableListM411of;
                return anonymousClass837A05.A2N();
            }
            i = 2132035415;
        }
        String strA0P = c41681s6.A0P(i);
        C24750yX.A0F(strA0P);
        boolean zA01 = ((C125315v5) C273418w.A0D(c1930098s.A02)).A01(fbUserSession, threadKey);
        if (!z4) {
            str = zA01 ? "page_admin_message" : "admin_message";
        } else if (c208089uI.A06) {
            str = zA01 ? "page_incoming_missed_admin_message" : "incoming_missed_admin_message";
        } else {
            int iOrdinal = AbstractC40711qG.A00(context).ordinal();
            str = zA01 ? (iOrdinal == 2 || iOrdinal == 1) ? "page_outgoing_missed_admin_message_chat_heads" : "page_outgoing_missed_admin_message" : (iOrdinal == 2 || iOrdinal == 1) ? "outgoing_missed_admin_message_chat_heads" : "outgoing_missed_admin_message";
        }
        immutableListM411of = ImmutableList.m411of((Object) AnonymousClass833.A01(new C21263AEs(fbUserSession, c120015lE, c125315v5, threadKey, c208089uI, c1930098s, str, z), strA0P));
        anonymousClass835.A0V = immutableListM411of;
        return anonymousClass837A05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A00, this.A03, this.A01, this.A02};
    }
}
