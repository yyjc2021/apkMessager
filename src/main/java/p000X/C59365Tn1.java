package p000X;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import com.facebook.location.platform.api.Location;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Tn1, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59365Tn1 implements U8j {
    public TGQ A00;
    public InterfaceC60108U8i A01;
    public AbstractC57228SjF A02;
    public U70 A03;
    public String A04;

    @Override // p000X.U8j
    public void Cup(AbstractC56858SZa abstractC56858SZa) {
        final InterfaceC60081U6y interfaceC60081U6y = new InterfaceC60081U6y() { // from class: X.Tn3
        };
        U70 u70 = this.A03;
        AbstractC57228SjF abstractC57228SjF = this.A02;
        if (abstractC57228SjF == null) {
            throw AnonymousClass001.A0R("Null transportContext");
        }
        String str = this.A04;
        if (str == null) {
            throw AnonymousClass001.A0R("Null transportName");
        }
        InterfaceC60108U8i interfaceC60108U8i = this.A01;
        if (interfaceC60108U8i == null) {
            throw AnonymousClass001.A0R("Null transformer");
        }
        TGQ tgq = this.A00;
        if (tgq == null) {
            throw AnonymousClass001.A0R("Null encoding");
        }
        if (!"".isEmpty()) {
            throw C18O.A0W("Missing required properties:", "");
        }
        C59369Tn5 c59369Tn5 = (C59369Tn5) u70;
        U72 u72 = c59369Tn5.A00;
        SR3 sr3 = (SR3) abstractC56858SZa;
        SU6 su6 = sr3.A00;
        SRC src = (SRC) abstractC57228SjF;
        String str2 = src.A01;
        if (str2 == null) {
            throw AnonymousClass001.A0R("Null backendName");
        }
        if (su6 == null) {
            throw AnonymousClass001.A0R("Null priority");
        }
        final SRC srcA00 = AbstractC57718Sts.A00(su6, str2, src.A02);
        HashMap mapA0w = AnonymousClass001.A0w();
        Long lValueOf = Long.valueOf(c59369Tn5.A02.BJb());
        Long lValueOf2 = Long.valueOf(c59369Tn5.A03.BJb());
        if (str == null) {
            throw AnonymousClass001.A0R("Null transportName");
        }
        final SRB srbA00 = AbstractC57717Str.A00(new TGZ(tgq, interfaceC60108U8i.A8s(sr3.A01)), null, lValueOf, lValueOf2, str, mapA0w);
        final Tn9 tn9 = (Tn9) u72;
        tn9.A04.execute(new Runnable() { // from class: X.TwI
            public static final String __redex_internal_original_name = "DefaultScheduler$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                long jInsert;
                long jInsert2;
                Tn9 tn92 = tn9;
                AbstractC57228SjF abstractC57228SjF2 = srcA00;
                AbstractC57227SjE abstractC57227SjE = srbA00;
                try {
                    InterfaceC60110U8l interfaceC60110U8l = tn92.A00;
                    SRC src2 = (SRC) abstractC57228SjF2;
                    String str3 = src2.A01;
                    InterfaceC60111U8m interfaceC60111U8mAWB = interfaceC60110U8l.AWB(str3);
                    if (interfaceC60111U8mAWB == null) {
                        Tn9.A05.warning(String.format("Transport backend '%s' is not registered", str3));
                        return;
                    }
                    SRB srbANF = interfaceC60111U8mAWB.ANF(abstractC57227SjE);
                    C59371TnB c59371TnB = (C59371TnB) tn92.A03;
                    SQLiteDatabase sQLiteDatabaseA00 = C59371TnB.A00(c59371TnB);
                    C59371TnB.A03(sQLiteDatabaseA00, c59371TnB);
                    try {
                        C59371TnB c59371TnB2 = (C59371TnB) tn92.A02;
                        SQLiteDatabase sQLiteDatabaseA002 = C59371TnB.A00(c59371TnB2);
                        AbstractC058503g.A01(sQLiteDatabaseA002, -1684447961);
                        try {
                            if (AbstractC56225RyY.A0S(c59371TnB2) >= ((SRG) c59371TnB2.A01).A04) {
                                c59371TnB2.ClS(SYX.CACHE_FULL, srbANF.A04, 1L);
                                jInsert2 = -1;
                            } else {
                                Long lA01 = C59371TnB.A01(sQLiteDatabaseA002, abstractC57228SjF2);
                                if (lA01 != null) {
                                    jInsert = lA01.longValue();
                                } else {
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("backend_name", src2.A01);
                                    contentValues.put("priority", Integer.valueOf(TKU.A00(src2.A00)));
                                    C18N.A1B(contentValues, "next_request_ms", 0);
                                    byte[] bArr = src2.A02;
                                    if (bArr != null) {
                                        contentValues.put(Location.EXTRAS, Base64.encodeToString(bArr, 0));
                                    }
                                    AbstractC058503g.A00(-45020059);
                                    jInsert = sQLiteDatabaseA002.insert("transport_contexts", null, contentValues);
                                    AbstractC058503g.A00(-688351506);
                                }
                                int i = ((SRG) c59371TnB2.A01).A02;
                                TGZ tgz = srbANF.A02;
                                byte[] bArr2 = tgz.A01;
                                int length = bArr2.length;
                                boolean z = length <= i;
                                ContentValues contentValues2 = new ContentValues();
                                AbstractC93744aC.A15(contentValues2, AbstractC76793hO.A00(26), jInsert);
                                contentValues2.put("transport_name", srbANF.A04);
                                contentValues2.put(AbstractC76793hO.A00(96), Long.valueOf(srbANF.A00));
                                contentValues2.put("uptime_ms", Long.valueOf(srbANF.A01));
                                contentValues2.put("payload_encoding", tgz.A00.A00);
                                contentValues2.put("code", srbANF.A03);
                                C18N.A1B(contentValues2, "num_attempts", 0);
                                contentValues2.put("inline", Boolean.valueOf(z));
                                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                                AbstractC058503g.A00(-1135452151);
                                jInsert2 = sQLiteDatabaseA002.insert("events", null, contentValues2);
                                AbstractC058503g.A00(385815105);
                                if (!z) {
                                    int iCeil = (int) Math.ceil(length / i);
                                    for (int i2 = 1; i2 <= iCeil; i2++) {
                                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, (i2 - 1) * i, Math.min(i2 * i, length));
                                        ContentValues contentValues3 = new ContentValues();
                                        AbstractC93744aC.A15(contentValues3, "event_id", jInsert2);
                                        C18N.A1B(contentValues3, "sequence_num", i2);
                                        contentValues3.put("bytes", bArrCopyOfRange);
                                        AbstractC058503g.A00(-2045053647);
                                        sQLiteDatabaseA002.insert("event_payloads", null, contentValues3);
                                        AbstractC058503g.A00(-111369025);
                                    }
                                }
                                Iterator itA12 = AnonymousClass001.A12(Collections.unmodifiableMap(srbANF.A05));
                                while (itA12.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                    ContentValues contentValues4 = new ContentValues();
                                    AbstractC93744aC.A15(contentValues4, "event_id", jInsert2);
                                    contentValues4.put("name", AnonymousClass001.A0j(entryA13));
                                    contentValues4.put("value", AnonymousClass001.A0i(entryA13));
                                    AbstractC058503g.A00(-17806623);
                                    sQLiteDatabaseA002.insert("event_metadata", null, contentValues4);
                                    AbstractC058503g.A00(84745537);
                                }
                            }
                            Long lValueOf3 = Long.valueOf(jInsert2);
                            sQLiteDatabaseA002.setTransactionSuccessful();
                            AbstractC058503g.A03(sQLiteDatabaseA002, 1571926387);
                            long jLongValue = lValueOf3.longValue();
                            if (jLongValue >= 1) {
                                AbstractC57719Stt.A00(srbANF, abstractC57228SjF2, jLongValue);
                            }
                            ((C59370TnA) tn92.A01).Cts(abstractC57228SjF2, 1, false);
                            sQLiteDatabaseA00.setTransactionSuccessful();
                            AbstractC058503g.A03(sQLiteDatabaseA00, 1896311136);
                        } catch (Throwable th) {
                            AbstractC058503g.A03(sQLiteDatabaseA002, -1029534431);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        AbstractC058503g.A03(sQLiteDatabaseA00, -274389898);
                        throw th2;
                    }
                } catch (Exception e) {
                    Tn9.A05.warning(AbstractC10760Rg.A1C("Error scheduling event ", e));
                }
            }
        });
    }
}
