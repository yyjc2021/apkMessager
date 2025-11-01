package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerCapabilities;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.71L */
/* loaded from: classes4.dex */
public final class C71L implements InterfaceC30112E8y {
    public AbstractC63362tn A00;
    public C4AO A01;
    public C4AO A02;
    public C4AO A03;
    public String A04;
    public List A05;
    public final int A06;
    public final long A07;
    public final Context A08;
    public final FbUserSession A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C6XG A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;

    public C71L(Context context, FbUserSession fbUserSession, C6XG c6xg, String str, String str2, String str3, String str4, int i, long j, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 8);
        this.A08 = context;
        this.A06 = i;
        this.A0E = str;
        this.A0D = str2;
        this.A0H = z;
        this.A0I = z2;
        this.A07 = j;
        this.A09 = fbUserSession;
        this.A0J = z3;
        this.A0F = str3;
        this.A0G = str4;
        this.A0C = c6xg;
        this.A0A = C273518x.A00(284);
        this.A0B = C273318u.A00(69421);
        this.A05 = C17700kr.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0012, code lost:
    
        if (p000X.C210179zS.A00() != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Uri A00(String str) {
        Uri uriA04 = null;
        if (str != null) {
            if (str.length() == 0) {
                C273418w.A0G(this.A0B);
            }
            try {
                uriA04 = C0C4.A04(str);
                return uriA04;
            } catch (SecurityException | UnsupportedOperationException unused) {
                return uriA04;
            }
        }
        return null;
    }

    public static final Sticker A01(C0C9 c0c9, C46294Lvm c46294Lvm, Sticker sticker, StickerCapabilities stickerCapabilities, C71L c71l, int i) {
        Uri uri;
        Uri uriA00 = c71l.A00(c0c9.A04(c46294Lvm.mResultSet.getNullableLong(i, 21), c46294Lvm.mResultSet.getString(i, 19), c46294Lvm.mResultSet.getString(i, 20), false));
        Uri uriA002 = c71l.A00(c0c9.A04(c46294Lvm.mResultSet.getNullableLong(i, 16), c46294Lvm.mResultSet.getString(i, 5), c46294Lvm.mResultSet.getString(i, 15), false));
        Uri uriA003 = c71l.A00(c0c9.A04(c46294Lvm.mResultSet.getNullableLong(i, 14), c46294Lvm.mResultSet.getString(i, 4), c46294Lvm.mResultSet.getString(i, 13), false));
        Uri uriA004 = c71l.A00(c0c9.A04(c46294Lvm.mResultSet.getNullableLong(i, 18), c46294Lvm.mResultSet.getString(i, 6), c46294Lvm.mResultSet.getString(i, 17), false));
        C143476nB c143476nB = new C143476nB();
        if (uriA00 == null) {
            C273418w.A0G(c71l.A0B);
            uriA00 = C210179zS.A00() ? null : Uri.EMPTY;
        }
        c143476nB.A04 = uriA00;
        if (sticker == null || (uri = sticker.A08) == null) {
            if (uriA002 != null) {
                uri = uriA002;
            } else if (uriA003 == null) {
                C273418w.A0G(c71l.A0B);
                uri = C210179zS.A00() ? null : Uri.EMPTY;
            } else {
                uri = uriA003;
            }
        }
        c143476nB.A08 = uri;
        c143476nB.A03(stickerCapabilities);
        String strValueOf = String.valueOf(c46294Lvm.mResultSet.getNullableLong(i, 3));
        C24750yX.A0G(strValueOf, 0);
        c143476nB.A0F = strValueOf;
        String strValueOf2 = String.valueOf(c46294Lvm.mResultSet.getLong(i, 2));
        C24750yX.A0G(strValueOf2, 0);
        c143476nB.A0D = strValueOf2;
        c143476nB.A0E = c46294Lvm.mResultSet.getString(i, 10);
        if (sticker == null) {
            uriA002 = uriA004;
        } else if (uriA002 == null) {
            if (uriA003 == null) {
                C273418w.A0G(c71l.A0B);
                uriA002 = C210179zS.A00() ? null : Uri.EMPTY;
            } else {
                uriA002 = uriA003;
            }
        }
        c143476nB.A01 = uriA002;
        return c143476nB.A00();
    }

    public static final C27201CqW A02(List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Sticker stickerA00 = ((C40884JWn) it.next()).A00();
            if (stickerA00 != null) {
                arrayListA0t.add(stickerA00);
            }
        }
        return new C27201CqW(C18N.A0d(arrayListA0t), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final SettableFuture A03(ThreadKey threadKey, C71L c71l, ImmutableList immutableList, String str, boolean z) throws NumberFormatException {
        String str2 = str;
        FbUserSession fbUserSession = c71l.A09;
        A04(fbUserSession, c71l);
        C4AO c4ao = c71l.A03;
        if (c4ao != null) {
            c4ao.cancel();
        }
        C4AO c4ao2 = c71l.A02;
        if (c4ao2 != null) {
            c4ao2.cancel();
        }
        C4AO c4ao3 = c71l.A01;
        if (c4ao3 != null) {
            c4ao3.cancel();
        }
        c71l.A02 = null;
        c71l.A03 = null;
        c71l.A01 = null;
        if (str == null) {
            str2 = "";
        }
        SettableFuture settableFutureA0f = C18N.A0f();
        if (immutableList != null && !immutableList.isEmpty()) {
            boolean z2 = false;
            int iA01 = AnonymousClass001.A01(((C03R) immutableList.get(0)).first);
            String str3 = (String) ((C03R) immutableList.get(0)).second;
            if (iA01 < c71l.A05.size()) {
                C40884JWn c40884JWn = (C40884JWn) c71l.A05.get(iA01);
                if (str3 != null) {
                    if (c40884JWn.A00 == null) {
                        C46258LvA c46258LvA = (C46258LvA) AbstractC29061Hl.A06(fbUserSession, 66926);
                        long j = Long.parseLong(str3);
                        double d = c71l.A0J ? C18O.A08(c71l.A08).density : 1.0d;
                        String str4 = c71l.A0E;
                        String str5 = c71l.A0D;
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c46258LvA, 0);
                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59036ThB(mailboxFutureImplA04, c46258LvA, str4, str5, d, j), false);
                        c71l.A01 = (C4AO) mailboxFutureImplA04.addResultCallback(new Ns4(fbUserSession, c71l, settableFutureA0f, str2, 3));
                        return settableFutureA0f;
                    }
                    z2 = true;
                }
                c40884JWn.A02 = z2;
                settableFutureA0f.set(A02(c71l.A05));
                return settableFutureA0f;
            }
        }
        C46258LvA c46258LvA2 = (C46258LvA) AbstractC29061Hl.A06(fbUserSession, 66926);
        boolean z3 = c71l.A0H;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c46258LvA2.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rARm, new C58998TgV(mailboxFutureImplA042, c46258LvA2, str2, z3), false);
        c71l.A03 = (C4AO) mailboxFutureImplA042.addResultCallback(new NsB(threadKey, c71l, settableFutureA0f, str2, z));
        return settableFutureA0f;
    }

    public static final void A04(FbUserSession fbUserSession, C71L c71l) {
        AbstractC63362tn abstractC63362tn = c71l.A00;
        if (abstractC63362tn != null) {
            AbstractC45281yp.A01(abstractC63362tn, (C4GJ) AbstractC29061Hl.A06(fbUserSession, 16585));
            c71l.A00 = null;
        }
    }

    public static final void A05(FbUserSession fbUserSession, C71L c71l, SettableFuture settableFuture, String str) {
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 66926);
        long j = c71l.A07;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59010Tgh(mailboxFeature, mailboxFutureImplA04, str, 2, j), false);
        c71l.A02 = (C4AO) mailboxFutureImplA04.addResultCallback(new C49638Nry(settableFuture, c71l, str, 4));
    }

    @Override // p000X.InterfaceC30112E8y
    public /* bridge */ /* synthetic */ ListenableFuture DCL(Object obj) {
        String str;
        boolean zBooleanValue;
        ThreadKey threadKey;
        C195009Hp c195009Hp = (C195009Hp) obj;
        ImmutableList immutableList = null;
        if (c195009Hp != null) {
            str = c195009Hp.A03;
            Boolean bool = (Boolean) c195009Hp.A00;
            zBooleanValue = bool != null ? bool.booleanValue() : false;
            threadKey = (ThreadKey) c195009Hp.A02;
            immutableList = (ImmutableList) c195009Hp.A01;
            return A03(threadKey, this, immutableList, str, zBooleanValue);
        }
        str = null;
        if (c195009Hp == null) {
            threadKey = null;
        } else {
            threadKey = (ThreadKey) c195009Hp.A02;
            immutableList = (ImmutableList) c195009Hp.A01;
        }
        return A03(threadKey, this, immutableList, str, zBooleanValue);
    }
}
