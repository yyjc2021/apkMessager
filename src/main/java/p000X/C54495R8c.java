package p000X;

import android.database.Cursor;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.ipc.media.MediaItem;
import com.facebook.ipc.media.data.MimeType;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;

/* renamed from: X.R8c, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54495R8c implements InterfaceC56088Rvd {
    public C2D2 A00;
    public final C273418w A03 = C273318u.A00(65552);
    public final C273418w A02 = C273318u.A00(148458);
    public final C273418w A01 = C273518x.A00(99493);
    public final Map A04 = AbstractC44812L6r.A1D();
    public final Object A06 = AnonymousClass001.A0S();
    public final Closeable A05 = new RJP(this);

    public static void A00(C51155Ol7 c51155Ol7, String str, Throwable th) {
        InterfaceC09250Jq interfaceC09250JqA04 = c51155Ol7.A04(str, "LocalMediaCursorImp", null, null);
        if (interfaceC09250JqA04 != null) {
            interfaceC09250JqA04.CxF(th);
            interfaceC09250JqA04.report();
        }
    }

    @Override // p000X.InterfaceC56088Rvd
    public void AGM(C2D2 c2d2) {
        C24750yX.A0G(c2d2, 0);
        synchronized (this.A06) {
            if (c2d2.A0A()) {
                c2d2.close();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0kr] */
    @Override // p000X.InterfaceC56088Rvd
    @Deprecated(message = "Use fetchMetaDataForFirstNItemsFuture")
    public synchronized List ATi(Cursor cursor, int i, boolean z) {
        ?? A0u;
        C54034Qmf c54034Qmf = (C54034Qmf) C273418w.A0D(this.A02);
        Map map = this.A04;
        C24750yX.A0B(map);
        if (i <= 0) {
            A0u = C17700kr.A00;
        } else {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            ArrayList arrayListA0u = AnonymousClass001.A0u(i);
            A0u = AnonymousClass001.A0u(i);
            if (cursor.getPosition() < -1) {
                cursor.moveToPosition(-1);
            }
            while (cursor.moveToNext() && cursor.getPosition() < i) {
                Long lValueOf = Long.valueOf(cursor.getLong(0));
                arrayListA0u.add(lValueOf);
                if (!map.containsKey(lValueOf) || !C54034Qmf.A04(cursor, (MediaItem) map.get(lValueOf))) {
                    if (cursor.getString(0).equals(MimeType.A00.rawType)) {
                        arrayListA0t2.add(lValueOf);
                        C54074Qnm c54074Qnm = (C54074Qnm) C273418w.A0D(c54034Qmf.A00);
                        String[] strArr = C54074Qnm.A06;
                        MediaItem mediaItemA09 = c54074Qnm.A09(cursor, true, true);
                        if (mediaItemA09 != null) {
                            map.put(Long.valueOf(mediaItemA09.A00.mediaStoreId), mediaItemA09);
                        }
                    } else if (cursor.getInt(1) == 3) {
                        arrayListA0t3.add(lValueOf);
                    } else {
                        arrayListA0t.add(lValueOf);
                    }
                }
            }
            if (!arrayListA0t.isEmpty()) {
                C54034Qmf.A02(c54034Qmf, C54034Qmf.A00(arrayListA0t), map, false);
            }
            if (!arrayListA0t3.isEmpty()) {
                C54034Qmf.A03(c54034Qmf, C54034Qmf.A00(arrayListA0t3), map, false, z);
            }
            Iterator itA0z = C18N.A0z(arrayListA0u);
            while (itA0z.hasNext()) {
                Long lValueOf2 = Long.valueOf(AnonymousClass001.A07(C18N.A0o(itA0z)));
                A0u.add(map.containsKey(lValueOf2) ? map.get(lValueOf2) : null);
            }
        }
        return A0u;
    }

    @Override // p000X.InterfaceC56088Rvd
    public C2D2 Ad6() {
        C2D2 c2d2A03;
        synchronized (this.A06) {
            C2D2 c2d2 = this.A00;
            if (c2d2 == null || !c2d2.A0A()) {
                c2d2A03 = C2D2.A03(this.A05);
                this.A00 = c2d2A03;
                C24750yX.A0K(c2d2A03, "null cannot be cast to non-null type com.facebook.common.references.CloseableReference<java.io.Closeable>");
            } else {
                C2D2 c2d22 = this.A00;
                if (c2d22 == null) {
                    throw AnonymousClass001.A0O();
                }
                c2d2A03 = c2d22.A07();
            }
        }
        return c2d2A03;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:13|101|14|(8:16|(1:18)|97|22|(4:24|(1:26)|30|(6:32|(3:104|34|(1:36)(1:109))|108|39|(1:41)(1:(1:44)(1:45))|42)(3:39|(0)(0)|42))|29|30|(0)(0))|21|97|22|(0)|29|30|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(18:53|106|54|(13:56|(1:58)|93|62|(8:64|(1:66)|95|74|(2:76|80)(1:(1:78)(1:79))|81|82|83)|69|(2:99|73)|95|74|(0)(0)|81|82|83)|61|93|62|(0)|69|(1:71)|99|73|95|74|(0)(0)|81|82|83) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006f, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
    
        A00((p000X.C51155Ol7) p000X.C273418w.A0D(r12.A01), "get_media_using_individual_ids_failure_for_custom_item", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0130, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0131, code lost:
    
        A00((p000X.C51155Ol7) p000X.C273418w.A0D(r12.A01), "is_custom", r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f A[Catch: NullPointerException -> 0x006f, all -> 0x01c8, TryCatch #2 {NullPointerException -> 0x006f, blocks: (B:22:0x0055, B:24:0x005f), top: B:97:0x0055, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a7 A[Catch: all -> 0x01c8, EDGE_INSN: B:109:0x00a7->B:39:0x00a7 BREAK  A[LOOP:0: B:33:0x0085->B:36:0x008d], TryCatch #5 {, blocks: (B:4:0x0002, B:6:0x000d, B:8:0x001b, B:11:0x0028, B:13:0x002f, B:14:0x0033, B:16:0x003d, B:22:0x0055, B:24:0x005f, B:30:0x007e, B:34:0x0087, B:36:0x008d, B:38:0x0098, B:39:0x00a7, B:41:0x00b1, B:42:0x00b4, B:44:0x00be, B:45:0x00c6, B:28:0x0070, B:20:0x0047, B:46:0x00ce, B:48:0x00dc, B:51:0x00e9, B:53:0x00f0, B:54:0x00f5, B:56:0x00ff, B:62:0x0117, B:64:0x0121, B:74:0x014f, B:80:0x0196, B:81:0x01a1, B:78:0x0158, B:79:0x0177, B:85:0x01aa, B:69:0x013e, B:71:0x0146, B:73:0x014c, B:87:0x01b9, B:68:0x0131, B:60:0x0109), top: B:103:0x0002, inners: #0, #1, #2, #3, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b1 A[Catch: all -> 0x01c8, TryCatch #5 {, blocks: (B:4:0x0002, B:6:0x000d, B:8:0x001b, B:11:0x0028, B:13:0x002f, B:14:0x0033, B:16:0x003d, B:22:0x0055, B:24:0x005f, B:30:0x007e, B:34:0x0087, B:36:0x008d, B:38:0x0098, B:39:0x00a7, B:41:0x00b1, B:42:0x00b4, B:44:0x00be, B:45:0x00c6, B:28:0x0070, B:20:0x0047, B:46:0x00ce, B:48:0x00dc, B:51:0x00e9, B:53:0x00f0, B:54:0x00f5, B:56:0x00ff, B:62:0x0117, B:64:0x0121, B:74:0x014f, B:80:0x0196, B:81:0x01a1, B:78:0x0158, B:79:0x0177, B:85:0x01aa, B:69:0x013e, B:71:0x0146, B:73:0x014c, B:87:0x01b9, B:68:0x0131, B:60:0x0109), top: B:103:0x0002, inners: #0, #1, #2, #3, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0121 A[Catch: NullPointerException -> 0x0130, all -> 0x01c8, TryCatch #0 {NullPointerException -> 0x0130, blocks: (B:62:0x0117, B:64:0x0121), top: B:93:0x0117, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0156  */
    @Override // p000X.InterfaceC56088Rvd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized MediaItem AyW(Cursor cursor, int i, int i2, long j, boolean z, boolean z2) {
        MediaItem mediaItem;
        boolean z3;
        int i3;
        boolean z4;
        boolean z5;
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A03);
        if (z2) {
            Map map = this.A04;
            Long lValueOf = Long.valueOf(j);
            mediaItem = (MediaItem) map.get(lValueOf);
            if (mediaItem != null) {
                C273418w.A0G(this.A02);
                if (C54034Qmf.A04(cursor, mediaItem)) {
                }
                return mediaItem;
            }
            mediaItem = null;
            if (!cursor.isClosed()) {
                cursor.moveToPosition(i);
                try {
                } catch (NullPointerException e) {
                    A00((C51155Ol7) C273418w.A0D(this.A01), "get_media_using_individual_ids_failure_is_video", e);
                }
                if (cursor.getPosition() < cursor.getCount()) {
                    z4 = true;
                    if (cursor.getInt(1) != 3) {
                    }
                    if (cursor.getPosition() < cursor.getCount()) {
                        z5 = true;
                        if (!cursor.getString(0).equals(MimeType.A00.rawType)) {
                        }
                        ArrayList arrayListA15 = ECG.A15(lValueOf);
                        if (z5) {
                            C54034Qmf c54034Qmf = (C54034Qmf) C273418w.A0D(this.A02);
                            if (!z5) {
                            }
                            mediaItem = (MediaItem) map.get(lValueOf);
                        } else {
                            for (int i4 = 0; i4 < i2; i4++) {
                                try {
                                    if (!cursor.moveToNext()) {
                                        break;
                                    }
                                    C18N.A1R(arrayListA15, cursor.getLong(0));
                                } catch (Exception e2) {
                                    A00((C51155Ol7) C273418w.A0D(this.A01), "get_media_using_individual_ids_failure", e2);
                                }
                            }
                            C54034Qmf c54034Qmf2 = (C54034Qmf) C273418w.A0D(this.A02);
                            if (!z5) {
                                c54034Qmf2.A05(cursor, map);
                            } else if (z4) {
                                C54034Qmf.A03(c54034Qmf2, C54034Qmf.A00(arrayListA15), map, z, true);
                            } else {
                                C54034Qmf.A02(c54034Qmf2, C54034Qmf.A00(arrayListA15), map, z);
                            }
                            mediaItem = (MediaItem) map.get(lValueOf);
                        }
                    }
                    z5 = false;
                    ArrayList arrayListA152 = ECG.A15(lValueOf);
                    if (z5) {
                    }
                }
                z4 = false;
                if (cursor.getPosition() < cursor.getCount()) {
                }
                z5 = false;
                ArrayList arrayListA1522 = ECG.A15(lValueOf);
                if (z5) {
                }
            }
            return mediaItem;
        }
        Map map2 = this.A04;
        Long lValueOf2 = Long.valueOf(j);
        mediaItem = (MediaItem) map2.get(lValueOf2);
        if (mediaItem != null) {
            C273418w.A0G(this.A02);
            if (C54034Qmf.A04(cursor, mediaItem)) {
            }
            return mediaItem;
        }
        if (!cursor.isClosed()) {
            cursor.moveToPosition(i);
            boolean z6 = true;
            try {
            } catch (NullPointerException e3) {
                A00((C51155Ol7) C273418w.A0D(this.A01), "is_video", e3);
            }
            try {
                try {
                    if (cursor.getPosition() < cursor.getCount()) {
                        z3 = true;
                        if (cursor.getInt(1) != 3) {
                        }
                        if (cursor.getPosition() < cursor.getCount()) {
                            if (cursor.getString(0).equals(MimeType.A00.rawType)) {
                            }
                            long j2 = cursor.getLong(0);
                            if (z6) {
                                ((C54034Qmf) C273418w.A0D(this.A02)).A05(cursor, map2);
                            } else if (z3) {
                                C54034Qmf c54034Qmf3 = (C54034Qmf) C273418w.A0D(this.A02);
                                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s <= %d AND %s >= %d", "_id", lValueOf2, "_id", Long.valueOf(j2));
                                C24750yX.A0C(strLocaleSafe);
                                C54034Qmf.A03(c54034Qmf3, strLocaleSafe, map2, z, true);
                            } else {
                                C54034Qmf c54034Qmf4 = (C54034Qmf) C273418w.A0D(this.A02);
                                String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("%s <= %d AND %s >= %d", "_id", lValueOf2, "_id", Long.valueOf(j2));
                                C24750yX.A0C(strLocaleSafe2);
                                C54034Qmf.A02(c54034Qmf4, strLocaleSafe2, map2, z);
                            }
                            mediaItem = (MediaItem) map2.get(lValueOf2);
                            return mediaItem;
                        }
                        z6 = false;
                        i3 = i + i2;
                        if (i3 < cursor.getCount() || !cursor.moveToPosition(i3)) {
                            cursor.moveToLast();
                        }
                        long j22 = cursor.getLong(0);
                        if (z6) {
                        }
                        mediaItem = (MediaItem) map2.get(lValueOf2);
                        return mediaItem;
                    }
                    long j222 = cursor.getLong(0);
                    if (z6) {
                    }
                    mediaItem = (MediaItem) map2.get(lValueOf2);
                    return mediaItem;
                } catch (Exception e4) {
                    A00((C51155Ol7) C273418w.A0D(this.A01), "get_column_index_id", e4);
                }
                cursor.moveToLast();
            } catch (Exception e5) {
                A00((C51155Ol7) C273418w.A0D(this.A01), "move_to_last", e5);
            }
            z3 = false;
            if (cursor.getPosition() < cursor.getCount()) {
            }
            z6 = false;
            i3 = i + i2;
            if (i3 < cursor.getCount()) {
            }
        }
        return null;
    }
}
