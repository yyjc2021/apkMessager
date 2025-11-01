package p000X;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.storage.cask.fbapps.FBCask;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: X.OjZ */
/* loaded from: classes10.dex */
public final class C51072OjZ extends C62982t8 {
    public static final String A09 = C51072OjZ.class.getName();
    public long A00;
    public InterfaceC17960lN A01;
    public ListenableFuture A02;
    public AnonymousClass469 A03;
    public LinkedHashMap A04;
    public boolean A05;
    public FBCask A06;
    public final Context A07;
    public final Q7q A08;

    public C51072OjZ() {
        super(C18P.A0H(), (InterfaceC75613dL) C272118f.A01(65820), ImmutableList.m413of(C272118f.A01(147578), C272118f.A01(147579), C272118f.A01(147577)), "savedvideos.db");
        Context contextA0H = C18P.A0H();
        FBCask fBCask = (FBCask) C272118f.A01(131131);
        AnonymousClass469 anonymousClass469 = (AnonymousClass469) C272118f.A01(16397);
        Q7q q7q = (Q7q) C272118f.A01(148475);
        InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
        this.A04 = C18N.A10();
        this.A03 = anonymousClass469;
        this.A08 = q7q;
        this.A01 = interfaceC17960lNA0P;
        this.A07 = contextA0H;
        this.A06 = fBCask;
        this.A02 = this.A03.submit(new CallableC51116OkM(this, AbstractC165637oT.A0G(C18P.A0H()), 14));
    }

    public static final long A00(C51072OjZ c51072OjZ, QL0 ql0) {
        long jA0B = ql0.A04;
        if (jA0B <= 0) {
            C1BN.A09();
            jA0B = C18N.A0B(C1CO.A08(), 36592348271149844L);
        }
        return jA0B - (c51072OjZ.A01.now() - ql0.A03);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r16v0 X.OjZ) */
    public static final synchronized void A01(C51072OjZ c51072OjZ) {
        String str;
        synchronized (c51072OjZ) {
            if (!c51072OjZ.A05) {
                SQLiteDatabase sQLiteDatabase = c51072OjZ.get();
                C24750yX.A0C(sQLiteDatabase);
                AbstractC058503g.A01(sQLiteDatabase, 1880385096);
                try {
                    C51117OkN c51117OkN = C51107OkD.A00;
                    Iterator it = C51117OkN.A00(sQLiteDatabase, null, null, -1).iterator();
                    while (it.hasNext()) {
                        QL0 ql0A01 = (QL0) it.next();
                        String str2 = ql0A01.A0D;
                        EnumC52194Pfb enumC52194Pfb = ql0A01.A09;
                        String.valueOf(enumC52194Pfb);
                        long j = c51072OjZ.A00;
                        long j2 = ql0A01.A06;
                        c51072OjZ.A00 = j + j2;
                        if (enumC52194Pfb == EnumC52194Pfb.A03 || j2 <= 0 || !new File(ql0A01.A0C).exists() || !((str = ql0A01.A0B) == null || new File(str).exists())) {
                            SQLiteDatabase sQLiteDatabase2 = c51072OjZ.get();
                            C24750yX.A0C(sQLiteDatabase2);
                            AbstractC058503g.A01(sQLiteDatabase2, -1897530152);
                            try {
                                try {
                                    C24750yX.A0G(str2, 1);
                                    sQLiteDatabase2.delete("saved_videos_analytics", C51113OkJ.A00, new String[]{str2});
                                    sQLiteDatabase2.delete("saved_videos", C51107OkD.A01, new String[]{str2});
                                    sQLiteDatabase2.delete("saved_video_stories", C51110OkG.A00, new String[]{str2});
                                    c51072OjZ.A00 -= j2;
                                    sQLiteDatabase2.setTransactionSuccessful();
                                    AbstractC058503g.A03(sQLiteDatabase2, 1300548143);
                                } catch (Exception e) {
                                    C18960nH.A0H(A09, "Exception in deleting video", e);
                                    throw e;
                                }
                            } catch (Throwable th) {
                                AbstractC058503g.A03(sQLiteDatabase2, -13121646);
                                throw th;
                            }
                        } else {
                            if (enumC52194Pfb == EnumC52194Pfb.A05) {
                                if (str2 == null) {
                                    str2 = "";
                                }
                                EnumC52194Pfb enumC52194Pfb2 = EnumC52194Pfb.A08;
                                InterfaceC17960lN interfaceC17960lN = c51072OjZ.A01;
                                String str3 = c51117OkN.A01(sQLiteDatabase, enumC52194Pfb2, str2, interfaceC17960lN.now()).A0D;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                ql0A01 = c51117OkN.A01(sQLiteDatabase, EnumC52194Pfb.A07, str3, interfaceC17960lN.now());
                            }
                            String str4 = ql0A01.A0D;
                            String.valueOf(ql0A01.A09);
                            c51072OjZ.A04.put(str4, ql0A01);
                        }
                    }
                    sQLiteDatabase.setTransactionSuccessful();
                    AbstractC058503g.A03(sQLiteDatabase, -647713447);
                    try {
                        SQLiteDatabase sQLiteDatabase3 = c51072OjZ.get();
                        C24750yX.A0C(sQLiteDatabase3);
                        AbstractC058503g.A01(sQLiteDatabase3, 7436531);
                        try {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            Cursor cursorQuery = sQLiteDatabase3.query("saved_video_stories", new String[]{TraceFieldType.VideoId}, null, null, null, null, null, null);
                            C24750yX.A0C(cursorQuery);
                            int columnIndex = cursorQuery.getColumnIndex(TraceFieldType.VideoId);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    do {
                                        String string = cursorQuery.getString(columnIndex);
                                        C24750yX.A0C(string);
                                        arrayListA0t.add(string);
                                    } while (cursorQuery.moveToNext());
                                }
                                cursorQuery.close();
                                Iterator it2 = arrayListA0t.iterator();
                                while (it2.hasNext()) {
                                    String strA0h = AnonymousClass001.A0h(it2);
                                    if (!c51072OjZ.A04.containsKey(strA0h)) {
                                        C24750yX.A0G(strA0h, 1);
                                        sQLiteDatabase3.delete("saved_video_stories", C51110OkG.A00, new String[]{strA0h});
                                    }
                                }
                                sQLiteDatabase3.setTransactionSuccessful();
                                AbstractC058503g.A03(sQLiteDatabase3, 895119338);
                                c51072OjZ.A05 = true;
                            } catch (Throwable th2) {
                                cursorQuery.close();
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            AbstractC058503g.A03(sQLiteDatabase3, 1103586879);
                            throw th3;
                        }
                    } catch (Throwable th4) {
                    }
                } catch (Throwable th5) {
                    AbstractC058503g.A03(sQLiteDatabase, -471377097);
                    throw th5;
                }
            }
        }
    }

    public final synchronized QL0 A06(String str) {
        if (str.length() == 0) {
            return null;
        }
        return (QL0) this.A04.get(str);
    }

    public boolean A07(String str) {
        C53474QIy c53474QIy;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        if (C18N.A1X(C1CO.A0B(C1BN.A06(interfaceC90234Iy), 0), 36310662841828475L)) {
            if (str == null) {
                str = "";
            }
            try {
                try {
                    QL0 ql0A06 = A06(str);
                    if (ql0A06 == null) {
                        c53474QIy = new C53474QIy(EnumC52194Pfb.A06, Pf8.A03, 0L, 0L);
                    } else {
                        File fileA0G = AnonymousClass001.A0G(ql0A06.A0C);
                        String str2 = ql0A06.A0B;
                        File fileA0G2 = str2 != null ? AnonymousClass001.A0G(str2) : null;
                        if (fileA0G.exists() && (fileA0G2 == null || fileA0G2.exists())) {
                            long j = ql0A06.A01 + ql0A06.A06;
                            long j2 = ql0A06.A00 + ql0A06.A05;
                            EnumC52194Pfb enumC52194Pfb = ql0A06.A09;
                            C24750yX.A0F(enumC52194Pfb);
                            Pf8 pf8 = ql0A06.A0A;
                            A00(this, ql0A06);
                            c53474QIy = new C53474QIy(enumC52194Pfb, pf8, j, j2);
                        } else {
                            c53474QIy = new C53474QIy(EnumC52194Pfb.A06, Pf8.A03, ql0A06.A06, 0L);
                        }
                    }
                } catch (IllegalStateException e) {
                    C18960nH.A0H(A09, "Exception getting download status", e);
                    c53474QIy = new C53474QIy(EnumC52194Pfb.A06, Pf8.A03, 0L, 0L);
                }
                EnumC52194Pfb enumC52194Pfb2 = c53474QIy.A02;
                if (enumC52194Pfb2 == EnumC52194Pfb.A04) {
                    return true;
                }
                if (enumC52194Pfb2 == EnumC52194Pfb.A05) {
                    if (C1Vd.A00(AbstractC53308QBp.A00, ECJ.A0S(), 100) <= (c53474QIy.A00 * 100) / c53474QIy.A01) {
                        return true;
                    }
                }
            } catch (IllegalStateException e2) {
                C18960nH.A0H(A09, "getDownloadStatus failed ", e2);
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean A08(String str) {
        boolean z;
        z = false;
        C24750yX.A0G(str, 0);
        QL0 ql0 = (QL0) this.A04.get(str);
        long jNow = ql0 == null ? this.A05 ? 0L : Long.MAX_VALUE : this.A01.now() - ql0.A02;
        QL0 ql0A06 = A06(str);
        if (ql0A06 == null || ql0A06.A09 != EnumC52194Pfb.A04) {
            if (jNow <= 172800000) {
                z = true;
            }
        } else if (A00(this, ql0A06) < 0) {
        }
        return z;
    }
}
