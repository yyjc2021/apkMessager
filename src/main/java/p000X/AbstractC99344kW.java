package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4kW */
/* loaded from: classes4.dex */
public abstract class AbstractC99344kW {
    public static final C0K4 A02 = AnonymousClass016.A01(C99354kX.A00);
    public static final ConcurrentHashMap A00 = new ConcurrentHashMap();
    public static final ScheduledExecutorService A01 = Executors.newSingleThreadScheduledExecutor();

    public static final Uri A00(File file, String str) {
        if (str != null) {
            File file2 = new File(str);
            if (!file2.exists() || !file2.isFile()) {
                file2 = AnonymousClass001.A0F(file, str);
                if (!file2.exists() || !file2.isFile()) {
                    C18960nH.A0E("[MP] MediaManager", AbstractC10760Rg.A0Z("persisted path is not null, but persisted file doesn't exist ", str));
                }
            }
            return Uri.fromFile(file2);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C1291766s A01(C1290166a c1290166a, InterfaceC164947n1 interfaceC164947n1, C1291466p c1291466p, long j) {
        Integer num;
        int iA00;
        boolean z;
        int i;
        byte[] bArr = c1291466p.A0Q;
        byte[] bArr2 = c1291466p.A0O;
        byte[] bArr3 = c1291466p.A0P;
        Long l = c1291466p.A0A;
        String str = c1291466p.A0K;
        List listA02 = A02(str);
        Integer num2 = c1291466p.A07;
        if (num2 != null) {
            iA00 = num2.intValue();
            int i2 = c1291466p.A02;
            num = C0RG.A01;
            if (i2 == AbstractC1291566q.A00(num) && ((i = c1291466p.A03) == AbstractC1291666r.A00(C0RG.A0C) || i == AbstractC1291666r.A00(C0RG.A0Y))) {
                iA00 = C66z.A00(C0RG.A0K);
            }
        } else {
            num = C0RG.A01;
            iA00 = C66z.A00(num);
        }
        int i3 = c1291466p.A02;
        int i4 = c1291466p.A03;
        byte[] bArr4 = c1291466p.A0R;
        Integer num3 = C0RG.A0C;
        if (i3 == AbstractC1291566q.A00(num3) && i4 == AbstractC1291666r.A00(num3) && (c1290166a == null || !c1290166a.A07)) {
            bArr4 = null;
        }
        boolean z2 = false;
        if (i4 != AbstractC1291666r.A00(num) && i4 != AbstractC1291666r.A00(C0RG.A07)) {
            if (i4 == AbstractC1291666r.A00(C0RG.A0j)) {
                if (c1290166a != null) {
                    z = c1290166a.A06;
                    if (z) {
                        if (bArr4 != null) {
                            z2 = true;
                        }
                    }
                }
            } else if (i4 == AbstractC1291666r.A00(num3)) {
                if (c1290166a != null) {
                    if (c1290166a.A07) {
                        if (bArr4 != null && A02(str) != null && i3 == AbstractC1291566q.A00(num3)) {
                        }
                    } else if (!c1290166a.A08) {
                    }
                }
            } else if (i4 == AbstractC1291666r.A00(C0RG.A0Y)) {
                int length = bArr4 != null ? bArr4.length : 0;
                if (i3 != AbstractC1291566q.A00(num) && length > 10 && c1290166a != null) {
                    z = c1290166a.A0H;
                    if (z) {
                    }
                }
            } else if (c1290166a != null) {
            }
        }
        String str2 = c1291466p.A0C;
        C1291766s c1291766s = (bArr == null || bArr2 == null || bArr3 == null || l == null || str2 == null) ? null : new C1291766s(Integer.valueOf(i3), str2, c1291466p.A0F, listA02, bArr, bArr2, bArr3, bArr4, iA00, c1291466p.A01, c1291466p.A00, l.longValue(), z2, c1291466p.A0M);
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint((int) j, c1291766s != null ? "got_valid_payload" : "got_empty_payload");
        }
        return c1291766s;
    }

    public static final List A02(String str) {
        List<String> listA0N;
        if (str != null && (listA0N = AbstractC18130li.A0N(AbstractC18130li.A0C("[", "]", str), new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0)) != null) {
            ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(listA0N, 10));
            for (String str2 : listA0N) {
                Integer numA0e = AbstractC18180ln.A0e(AbstractC18130li.A0A(str2).toString());
                if (numA0e != null) {
                    arrayList.add(numA0e);
                } else {
                    C18960nH.A0E("[MP] MediaManager", AbstractC10760Rg.A0k("pjpeg", " getIntListFromString/Invalid element: ", str2));
                }
            }
            return arrayList;
        }
        return null;
    }

    public static final void A03(Context context, Uri uri, Uri uri2, Uri uri3, C1290166a c1290166a, InterfaceC55932Rsi interfaceC55932Rsi, InterfaceC56067RvH interfaceC56067RvH, InterfaceC164947n1 interfaceC164947n1, C1291766s c1291766s, C4KV c4kv, String str, String str2, int i, int i2, long j, boolean z, boolean z2) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(c4kv, 1);
        C24750yX.A0G(uri2, 5);
        C24750yX.A0G(str, 6);
        int i3 = (int) j;
        Integer numValueOf = Integer.valueOf(i3);
        ConcurrentHashMap concurrentHashMap = A00;
        concurrentHashMap.put(numValueOf, (short) 2);
        if (interfaceC164947n1 != null && !interfaceC164947n1.isMarkerOn(i3)) {
            interfaceC164947n1.markerStart(i3);
            interfaceC164947n1.markerAnnotate(i3, "attachment_pk", j);
            interfaceC164947n1.markerAnnotate(i3, "start_from_metadata", false);
            Integer num = c1291766s.A04;
            if (num != null) {
                interfaceC164947n1.markerAnnotate(i3, TraceFieldType.ContentType, num.intValue());
            }
            interfaceC164947n1.markerAnnotate(i3, "media_type", c1291766s.A00);
            interfaceC164947n1.markerAnnotate(i3, "mime_type", c1291766s.A06);
            int iA00 = AbstractC1291566q.A00(C0RG.A01);
            if (num != null && num.intValue() == iA00 && c1291766s.A07 != null) {
                interfaceC164947n1.markerAnnotate(i3, "pjpeg-preview-bytes-requested", c1291766s.A02);
                interfaceC164947n1.markerAnnotate(i3, "pjpeg-preview-scan-number", c1291766s.A01);
            }
            String str3 = ConstantsKt.CAMERA_ID_BACK;
            byte[] bArr = c1291766s.A0D;
            String str4 = ConstantsKt.CAMERA_ID_FRONT;
            if (bArr != null) {
                str4 = ConstantsKt.CAMERA_ID_BACK;
            }
            interfaceC164947n1.markerAnnotate(i3, "has_sidecar", str4);
            byte[] bArr2 = c1291766s.A0C;
            String str5 = ConstantsKt.CAMERA_ID_FRONT;
            if (bArr2 != null) {
                str5 = ConstantsKt.CAMERA_ID_BACK;
            }
            interfaceC164947n1.markerAnnotate(i3, "has_plaintext_hash", str5);
            byte[] bArr3 = c1291766s.A0A;
            String str6 = ConstantsKt.CAMERA_ID_FRONT;
            if (bArr3 != null) {
                str6 = ConstantsKt.CAMERA_ID_BACK;
            }
            interfaceC164947n1.markerAnnotate(i3, "has_file_enc", str6);
            byte[] bArr4 = c1291766s.A0B;
            String str7 = ConstantsKt.CAMERA_ID_FRONT;
            if (bArr4 != null) {
                str7 = ConstantsKt.CAMERA_ID_BACK;
            }
            interfaceC164947n1.markerAnnotate(i3, "has_media_key", str7);
            Long lValueOf = Long.valueOf(c1291766s.A03);
            String str8 = ConstantsKt.CAMERA_ID_FRONT;
            if (lValueOf != null) {
                str8 = ConstantsKt.CAMERA_ID_BACK;
            }
            interfaceC164947n1.markerAnnotate(i3, "has_media_key_timestamp", str8);
            if (c1291766s.A05 == null) {
                str3 = ConstantsKt.CAMERA_ID_FRONT;
            }
            interfaceC164947n1.markerAnnotate(i3, "has_direct_path", str3);
            interfaceC164947n1.markerPoint(i3, "metadata_query_start");
        }
        concurrentHashMap.put(numValueOf, (short) 2);
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint(i3, z2 ? "fallback_e2ee_attachment_start" : "fetch_e2ee_attachment_start");
        }
        C51038Oix c51038Oix = new C51038Oix(context, uri, uri2, uri3, c1290166a, interfaceC55932Rsi, interfaceC56067RvH, interfaceC164947n1, c1291766s, c4kv, str, j, z, z2);
        C0K4 c0k4 = C51034Ois.A01;
        if (!c1291766s.A09) {
            if (interfaceC164947n1 != null) {
                interfaceC164947n1.markerPoint(i3, "file_based_download");
            }
            Long lValueOf2 = Long.valueOf(j);
            C56579SIt c56579SIt = new C56579SIt(c4kv);
            int i4 = c1291766s.A00;
            byte[] bArr5 = c1291766s.A0C;
            byte[] bArr6 = c1291766s.A0A;
            byte[] bArr7 = c1291766s.A0B;
            long j2 = c1291766s.A03;
            String str9 = c1291766s.A05;
            byte[] bArr8 = c1291766s.A0D;
            List list = c1291766s.A07;
            int i5 = c1291766s.A01;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c56579SIt.mMailboxApiHandleMetaProvider.ARm(2);
            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
            if (!interfaceExecutorC879147rARm.CtE(new C56312S0g(uri2, c56579SIt, mailboxFutureImpl, lValueOf2, str9, str2, list, bArr5, bArr6, bArr7, bArr8, i4, i5, j2))) {
                mailboxFutureImpl.cancel(false);
            }
            mailboxFutureImpl.addResultCallback(new C51041Oj1(context, uri, uri2, c1290166a, c51038Oix, interfaceC56067RvH, interfaceC164947n1, c1291766s, lValueOf2, str));
            return;
        }
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint(i3, "streaming_download");
        }
        Long lValueOf3 = Long.valueOf(j);
        ConcurrentLinkedQueue concurrentLinkedQueue = ((C47723Mn8) C51034Ois.A01.getValue()).A00;
        ExecutorService executorService = (ExecutorService) concurrentLinkedQueue.poll();
        concurrentLinkedQueue.offer(executorService);
        C24750yX.A0F(executorService);
        byte[] bArr9 = c1291766s.A0D;
        if (bArr9 == null) {
            c51038Oix.C4p(null, AnonymousClass001.A0P("sideCar is null for streaming download"), -102);
            return;
        }
        C56579SIt c56579SIt2 = new C56579SIt(c4kv);
        int i6 = c1291766s.A00;
        byte[] bArr10 = c1291766s.A0C;
        byte[] bArr11 = c1291766s.A0A;
        byte[] bArr12 = c1291766s.A0B;
        long j3 = c1291766s.A03;
        String str10 = c1291766s.A05;
        List list2 = c1291766s.A07;
        C51768P1n c51768P1n = new C51768P1n(c51038Oix, executorService);
        P1l p1l = new P1l(c51038Oix, executorService);
        P1m p1m = new P1m(context, uri, uri2, c51038Oix, str, executorService);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c56579SIt2, 2);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        if (interfaceExecutorC879147rA0P.CtE(new C59105TiI(uri2, p1l, p1m, c51768P1n, c56579SIt2, mailboxFutureImplA04, lValueOf3, str10, str2, list2, bArr10, bArr11, bArr12, bArr9, i6, i, i2, j3))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x01c1 A[PHI: r12
      0x01c1: PHI (r12v2 byte[]) = (r12v1 byte[]), (r12v4 byte[]) binds: [B:159:0x01be, B:145:0x017a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0210  */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.66c, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(final Context context, final Uri uri, final C1290166a c1290166a, final C66R c66r, final C66S c66s, final InterfaceC164187lj interfaceC164187lj, final InterfaceC164947n1 interfaceC164947n1, final C66T c66t, final C4KV c4kv, File file, final String str, final String str2, String str3, final long j) {
        C1290466e c1290466e;
        Integer num;
        byte[] bArr;
        String str4;
        Uri uriA04;
        String path;
        C51762P0y c51762P0y;
        C51762P0y c51762P0y2;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(c4kv, 1);
        C24750yX.A0G(str, 2);
        final ?? r5 = new C0JW(str, j, str2) { // from class: X.66c
            public final long A00;
            public final String A01;
            public final String A02;

            {
                this.A02 = str;
                this.A00 = j;
                this.A01 = str2;
            }

            public boolean equals(Object obj) {
                if (this != obj) {
                    if (obj instanceof C66c) {
                        C66c c66c = (C66c) obj;
                        if (!C24750yX.areEqual(this.A02, c66c.A02) || this.A00 != c66c.A00 || !C24750yX.areEqual(this.A01, c66c.A01)) {
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                int iHashCode = this.A02.hashCode() * 31;
                long j2 = this.A00;
                int i = (iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31;
                String str5 = this.A01;
                return i + (str5 == null ? 0 : str5.hashCode());
            }
        };
        synchronized (C1290366d.A01) {
            c1290466e = (C1290466e) C1290366d.A00.get(r5);
        }
        if (!c1290166a.A0I && c1290466e != null) {
            interfaceC164187lj.CEJ(c1290466e.A04, null);
            interfaceC164187lj.CFS(c1290466e, null);
            return;
        }
        final int i = (int) j;
        A00.put(Integer.valueOf(i), (short) 1);
        if (interfaceC164947n1 != null && !interfaceC164947n1.isMarkerOn(i)) {
            interfaceC164947n1.markerStart(i);
            interfaceC164947n1.markerAnnotate(i, "attachment_pk", j);
            interfaceC164947n1.markerAnnotate(i, "start_from_metadata", true);
            interfaceC164947n1.markerPoint(i, "metadata_query_start");
        }
        final C22I c22i = new C22I();
        if (file == null) {
            C18960nH.A0E("[MP] MediaManager", "mediaBankRoot is null");
            if (interfaceC164947n1 != null) {
                interfaceC164947n1.markerAnnotate(i, "error", "mediaBankRoot is null");
            }
            A06(interfaceC164947n1, i, (short) 3);
            interfaceC164187lj.CEJ(null, "mediaBankRoot is null");
            A05(c22i, interfaceC164187lj, interfaceC164947n1, null, "mediaBankRoot", "mediaBankRoot is null", i);
        } else {
            C0MD c0md = new C0MD();
            C0MD.A07(C0P9.A03.A00(context), c0md, file, "");
            final C09370Kj c09370KjA0A = c0md.A0A();
            final File fileA00 = C5KD.A00(context, c09370KjA0A, str);
            C1290566f c1290566f = (C1290566f) A02.getValue();
            ScheduledExecutorService scheduledExecutorService = A01;
            C24750yX.A0D(scheduledExecutorService);
            InterfaceC55862RrG interfaceC55862RrG = new InterfaceC55862RrG() { // from class: X.66g
                @Override // p000X.InterfaceC55862RrG
                public void C4W(C1291466p c1291466p, String str5) {
                    C24750yX.A0G(str5, 1);
                    C18960nH.A0E("[MP] MediaManager", AbstractC10760Rg.A0W("Failed to retrieve metadata for attachment ", j));
                    String strA0Z = AbstractC10760Rg.A0Z("Failed to retrieve metadata for attachment/", str5);
                    InterfaceC164947n1 interfaceC164947n12 = interfaceC164947n1;
                    int i2 = i;
                    AbstractC99344kW.A07(interfaceC164947n12, c1291466p, i2);
                    InterfaceC164187lj interfaceC164187lj2 = interfaceC164187lj;
                    interfaceC164187lj2.CEJ(c1291466p, strA0Z);
                    if (interfaceC164947n12 != null) {
                        interfaceC164947n12.markerAnnotate(i2, "resolution_code", C66P.A0B.value);
                        interfaceC164947n12.markerAnnotate(i2, "error", strA0Z);
                    }
                    AbstractC99344kW.A06(interfaceC164947n12, i2, (short) 3);
                    AbstractC99344kW.A05(c22i, interfaceC164187lj2, interfaceC164947n12, null, "onFailure", strA0Z, i2);
                }

                /* JADX WARN: Removed duplicated region for block: B:105:0x025f  */
                /* JADX WARN: Removed duplicated region for block: B:119:0x02cf  */
                /* JADX WARN: Removed duplicated region for block: B:122:0x02ef  */
                /* JADX WARN: Removed duplicated region for block: B:143:0x0347  */
                /* JADX WARN: Removed duplicated region for block: B:145:0x034a  */
                /* JADX WARN: Removed duplicated region for block: B:151:0x0367  */
                /* JADX WARN: Removed duplicated region for block: B:153:0x036b  */
                /* JADX WARN: Removed duplicated region for block: B:155:0x036f  */
                /* JADX WARN: Removed duplicated region for block: B:156:0x0371  */
                /* JADX WARN: Removed duplicated region for block: B:159:0x0384  */
                /* JADX WARN: Removed duplicated region for block: B:160:0x0397  */
                /* JADX WARN: Removed duplicated region for block: B:45:0x00c9  */
                /* JADX WARN: Removed duplicated region for block: B:48:0x00f5  */
                /* JADX WARN: Removed duplicated region for block: B:75:0x0185  */
                /* JADX WARN: Removed duplicated region for block: B:76:0x0187  */
                /* JADX WARN: Removed duplicated region for block: B:79:0x01a8  */
                /* JADX WARN: Removed duplicated region for block: B:85:0x01f3  */
                @Override // p000X.InterfaceC55862RrG
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void CEK(final C1291466p c1291466p) throws NumberFormatException {
                    int size;
                    final InterfaceC164947n1 interfaceC164947n12;
                    String str5;
                    C22I c22i2;
                    String str6;
                    int i2;
                    String str7;
                    C48Y c54383R3i;
                    C48Y c54381R3g;
                    String str8;
                    boolean z;
                    String queryParameter;
                    BTS bts;
                    String path2;
                    String str9;
                    Uri uriA042;
                    List listA02 = AbstractC99344kW.A02(c1291466p.A0K);
                    final C1290166a c1290166a2 = c1290166a;
                    if (listA02 != null && c1291466p.A02 == AbstractC1291566q.A00(C0RG.A01) && c1290166a2.A0F && c1291466p.A0R != null && !listA02.isEmpty()) {
                        long j2 = c1290166a2.A04 * OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
                        int i3 = c1290166a2.A02 - 1;
                        int i4 = 0;
                        if (c1290166a2.A0E) {
                            int size2 = listA02.size();
                            int iIntValue = 0;
                            int i5 = 0;
                            int i6 = 0;
                            int i7 = 0;
                            while (i4 < size2) {
                                iIntValue += ((Number) listA02.get(i4)).intValue();
                                if (i4 == i3) {
                                    i5 = iIntValue;
                                }
                                if (i6 == 0 && iIntValue >= j2) {
                                    i7 = i4;
                                    i6 = iIntValue;
                                }
                                i4++;
                            }
                            if (iIntValue <= j2) {
                                c1291466p.A01 = -1;
                                size = listA02.size() - 1;
                            } else {
                                int i8 = (iIntValue * c1290166a2.A01) / 100;
                                if (i5 >= i8 || i6 >= i8) {
                                    c1291466p.A01 = Math.max(i5, i6);
                                    size = Math.max(i3, i7);
                                } else {
                                    int iMax = Math.max(i5, i6);
                                    size = Math.max(i3, i7) + 1;
                                    int iA05 = AnonymousClass001.A05(listA02);
                                    while (size < iA05) {
                                        iMax += AbstractC93754aD.A06(listA02, size);
                                        if (iMax >= i8) {
                                            c1291466p.A01 = iMax;
                                            break;
                                        }
                                        size++;
                                    }
                                    c1291466p.A01 = -1;
                                    size = listA02.size() - 1;
                                }
                            }
                            final InterfaceC164187lj interfaceC164187lj2 = interfaceC164187lj;
                            interfaceC164187lj2.CEJ(c1291466p, null);
                            interfaceC164947n12 = interfaceC164947n1;
                            int i9 = i;
                            AbstractC99344kW.A07(interfaceC164947n12, c1291466p, i9);
                            if (interfaceC164947n12 != null) {
                            }
                            final long j3 = j;
                            final C1291766s c1291766sA01 = AbstractC99344kW.A01(c1290166a2, interfaceC164947n12, c1291466p, j3);
                            final C09370Kj c09370Kj = c09370KjA0A;
                            final Uri uriA00 = AbstractC99344kW.A00(c09370Kj, c1291466p.A0G);
                            C143006mP c143006mP = C143006mP.A00;
                            final File file2 = fileA00;
                            final Uri uriA03 = c143006mP.A03(uriA00, c1290166a2, c1291466p, file2, null);
                            str5 = c1291466p.A0J;
                            if (str5 != null) {
                                if (interfaceC164947n12 != null) {
                                }
                                C4KV c4kv2 = c4kv;
                                C66S c66s2 = c66s;
                                C66T c66t2 = c66t;
                                c22i2 = new C22I();
                                C0K4 c0k4 = C51034Ois.A01;
                                String strA00 = AbstractC50862Ofx.A00(3);
                                C22I c22i3 = new C22I();
                                str6 = c1291466p.A0I;
                                if (str6 == null) {
                                }
                            }
                            c22i2.A04(c54381R3g);
                        }
                        int iMin = Math.min(i3 + 1, listA02.size());
                        int iA06 = 0;
                        while (i4 < iMin) {
                            iA06 += AbstractC93754aD.A06(listA02, i4);
                            i4++;
                        }
                        c1291466p.A01 = iA06;
                        c1291466p.A00 = i3;
                        final InterfaceC164187lj interfaceC164187lj22 = interfaceC164187lj;
                        interfaceC164187lj22.CEJ(c1291466p, null);
                        interfaceC164947n12 = interfaceC164947n1;
                        int i92 = i;
                        AbstractC99344kW.A07(interfaceC164947n12, c1291466p, i92);
                        if (interfaceC164947n12 != null) {
                            interfaceC164947n12.markerPoint(i92, "metadata_query_end");
                        }
                        final long j32 = j;
                        final C1291766s c1291766sA012 = AbstractC99344kW.A01(c1290166a2, interfaceC164947n12, c1291466p, j32);
                        final C09370Kj c09370Kj2 = c09370KjA0A;
                        final Uri uriA002 = AbstractC99344kW.A00(c09370Kj2, c1291466p.A0G);
                        C143006mP c143006mP2 = C143006mP.A00;
                        final File file22 = fileA00;
                        final Uri uriA032 = c143006mP2.A03(uriA002, c1290166a2, c1291466p, file22, null);
                        str5 = c1291466p.A0J;
                        if (str5 != null || c1291466p.A0I != null) {
                            if (interfaceC164947n12 != null) {
                                interfaceC164947n12.markerPoint(i92, "receiver_fetch_cdn_url_start");
                            }
                            C4KV c4kv22 = c4kv;
                            C66S c66s22 = c66s;
                            C66T c66t22 = c66t;
                            c22i2 = new C22I();
                            C0K4 c0k42 = C51034Ois.A01;
                            String strA002 = AbstractC50862Ofx.A00(3);
                            C22I c22i32 = new C22I();
                            str6 = c1291466p.A0I;
                            if (str6 == null) {
                                if (System.currentTimeMillis() < AbstractC93754aD.A09(c1291466p.A0B)) {
                                    if (interfaceC164947n12 != null) {
                                        interfaceC164947n12.markerPoint((int) j32, "receiver_fetch_use_cdn_url");
                                    }
                                    c22i32.A05(str6);
                                } else if (c66s22 != C66S.A05) {
                                    C18960nH.A0F(strA002, "fetchReceiverFetchCDNUrl skipping fetching CDN url from OHAI");
                                    if (interfaceC164947n12 != null) {
                                        i2 = (int) j32;
                                        str7 = "receiver_fetch_skip_cdn_url";
                                        interfaceC164947n12.markerPoint(i2, str7);
                                    }
                                    c22i32.A03();
                                } else if (str5 == null) {
                                    C18960nH.A0E(strA002, "fetchReceiverFetchCDNUrl, receiverFetchId is null");
                                    if (interfaceC164947n12 != null) {
                                        i2 = (int) j32;
                                        str7 = "receiver_fetch_id_empty";
                                        interfaceC164947n12.markerPoint(i2, str7);
                                    }
                                    c22i32.A03();
                                } else {
                                    C56308S0a c56308S0a = new C56308S0a(c4kv22);
                                    if (c66t22 != null) {
                                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                                        if (c66t22.A01.A02 == C02P.A0Q && C18N.A1X(interfaceC90164IoA08, 36313789599784725L)) {
                                            if (interfaceC164947n12 != null) {
                                                interfaceC164947n12.markerPoint((int) j32, "receiver_fetch_over_graphql_start");
                                            }
                                            c66t22.A02.A02(new C34813Gfn(c66t22, new C58943TfR(c22i32, interfaceC164947n12, c56308S0a, str5, j32), str5), null, null, "LS_MediaReceiverFetch");
                                        } else {
                                            if (interfaceC164947n12 != null) {
                                                interfaceC164947n12.markerPoint((int) j32, "receiver_fetch_over_dasm_start");
                                            }
                                            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c56308S0a, 0);
                                            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                            MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                            if (!interfaceExecutorC879147rA0P.CtE(new C59030Th2(c56308S0a, mailboxFutureImplA042, mailboxFutureImplA04, str5, 3, j32))) {
                                                mailboxFutureImplA04.cancel(false);
                                                mailboxFutureImplA042.cancel(false);
                                            }
                                            mailboxFutureImplA042.addResultCallback(new C59030Th2(c22i32, interfaceC164947n12, c56308S0a, str5, 2, j32));
                                        }
                                    }
                                }
                                c22i32.A04(new C3OL(c22i2, 0));
                                c54383R3i = new C54383R3i(context, uriA002, uri, c22i, c1290166a2, interfaceC164187lj22, interfaceC164947n12, c1291766sA012, c1291466p, file22, str, i92);
                            }
                            c22i2.A04(c54381R3g);
                        }
                        if (c1291466p.A0N) {
                            if (interfaceC164947n12 != null) {
                                interfaceC164947n12.markerPoint(i92, "handle_legacy_attachment_start");
                            }
                            Context context2 = context;
                            C4KV c4kv3 = c4kv;
                            String str10 = str;
                            Uri uri2 = uri;
                            R5B r5b = new R5B(c22i, c1290166a2, interfaceC164187lj22, interfaceC164947n12, c1291766sA012, c1291466p, file22, i92);
                            C66R c66r2 = c66r;
                            C18O.A1P(c09370Kj2, 6, file22);
                            int i10 = (int) j32;
                            boolean z2 = false;
                            if (c1291466p.A03 != AbstractC1291666r.A00(C0RG.A0Y) || (str9 = c1291466p.A0F) == null || !C24750yX.A0W("video/", 1, str9)) {
                                if (!c1291466p.A00()) {
                                    if (interfaceC164947n12 != null) {
                                        interfaceC164947n12.markerPoint(i10, "handle_legacy_image");
                                    }
                                    String str11 = c1291466p.A0D;
                                    if (str11 != null) {
                                        Uri uriA0F = AbstractC93734aB.A0F(str11);
                                        if (c66r2 != null) {
                                            c22i2 = c66r2.A00(uriA0F, C66S.A02, r5b);
                                            c54381R3g = new C54381R3g(context2, uri2, c66r2, r5b, interfaceC164947n12, c1291466p, c4kv3, c09370Kj2, file22, str10, j32);
                                            c22i2.A04(c54381R3g);
                                        }
                                        return;
                                    }
                                } else if (interfaceC164947n12 != null) {
                                    interfaceC164947n12.markerPoint(i10, "handle_legacy_document");
                                }
                                AbstractC53945Qjb.A01(context2, uri2, c66r2, r5b, interfaceC164947n12, c1291466p, c4kv3, c09370Kj2, file22, str10, j32);
                                return;
                            }
                            if (interfaceC164947n12 != null) {
                                interfaceC164947n12.markerPoint(i10, "handle_legacy_video");
                            }
                            String str12 = c1291466p.A0E;
                            Long l = c1291466p.A09;
                            if (str12 != null && l != null) {
                                long jLongValue = l.longValue();
                                if (jLongValue != 0 && System.currentTimeMillis() >= jLongValue) {
                                    z2 = true;
                                }
                            }
                            if (z2) {
                                if (str12 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                AbstractC53945Qjb.A02(context2, uri2, r5b, interfaceC164947n12, c1291466p, c4kv3, file22, str12, str10, j32);
                                return;
                            }
                            String str13 = c1291466p.A0D;
                            if (str13 != null) {
                                if (interfaceC164947n12 != null) {
                                    interfaceC164947n12.markerPoint(i10, "return_legacy_cdn_uri");
                                }
                                uriA042 = C0C4.A04(str13);
                            } else {
                                uriA042 = null;
                            }
                            r5b.Ccn(uriA042);
                            return;
                        }
                        String str14 = str;
                        final C4KV c4kv4 = c4kv;
                        c22i2 = new C22I();
                        if (uriA032 == null || (path2 = uriA032.getPath()) == null) {
                            long j4 = c1291466p.A04;
                            long j5 = c1290166a2.A00 * 86400000;
                            boolean z3 = j4 >= j5;
                            if (interfaceC164947n12 != null) {
                                int i11 = (int) j32;
                                interfaceC164947n12.markerAnnotate(i11, "message_age_ms", j4);
                                interfaceC164947n12.markerAnnotate(i11, "message_expire_ms", j5);
                            }
                            if ((c1290166a2.A0A || c1290166a2.A09) && (str8 = c1291466p.A0C) != null) {
                                try {
                                    Uri uriA043 = C0C4.A04(str8);
                                    C24750yX.A0C(uriA043);
                                    queryParameter = uriA043.getQueryParameter("oe");
                                } catch (NumberFormatException | Exception unused) {
                                    z = false;
                                }
                                if (queryParameter != null) {
                                    long j6 = Long.parseLong(queryParameter, 16);
                                    if (interfaceC164947n12 != null) {
                                        interfaceC164947n12.markerAnnotate((int) j32, "direct_path_expire_in_seconds", j6);
                                    }
                                    z = true;
                                    if (j6 >= System.currentTimeMillis() / 1000) {
                                        z = false;
                                    }
                                    if (interfaceC164947n12 != null) {
                                        int i12 = (int) j32;
                                        interfaceC164947n12.markerAnnotate(i12, "expired_from_message_age", z3);
                                        interfaceC164947n12.markerAnnotate(i12, "expired_from_direct_path", z);
                                        interfaceC164947n12.markerAnnotate(i12, "eb_attachment_restore", c1290166a2.A09);
                                    }
                                    if (!c1290166a2.A09) {
                                        if (z3) {
                                        }
                                        c22i2.A03();
                                        final C22I c22i4 = c22i;
                                        c54383R3i = new C48Y() { // from class: X.66t
                                            /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
                                            
                                                if (r3.isEmpty() == false) goto L30;
                                             */
                                            /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
                                            @Override // p000X.C48Y
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                            */
                                            public /* bridge */ /* synthetic */ void Ct4(Object obj) {
                                                String str15 = (String) obj;
                                                ScheduledExecutorService scheduledExecutorService2 = AbstractC99344kW.A01;
                                                InterfaceC164187lj interfaceC164187lj3 = interfaceC164187lj22;
                                                C22I c22i5 = c22i4;
                                                C4KV c4kv5 = c4kv4;
                                                C1290166a c1290166a3 = c1290166a2;
                                                InterfaceC164947n1 interfaceC164947n13 = interfaceC164947n12;
                                                C09370Kj c09370Kj3 = c09370Kj2;
                                                File file3 = file22;
                                                long j7 = j32;
                                                Uri uri3 = uriA002;
                                                Uri uri4 = uriA032;
                                                C1291466p c1291466p2 = c1291466p;
                                                C1291766s c1291766s = c1291766sA012;
                                                Integer num2 = str15 != null ? C0RG.A01 : C0RG.A00;
                                                int i13 = (int) j7;
                                                if (str15 != null) {
                                                    if (c1291466p2.A03 != AbstractC1291666r.A00(C0RG.A15)) {
                                                        int i14 = c1291466p2.A02;
                                                        Integer num3 = C0RG.A0C;
                                                        if (i14 != AbstractC1291566q.A00(num3)) {
                                                            if (i14 == AbstractC1291566q.A00(C0RG.A01)) {
                                                                Integer num4 = c1291466p2.A07;
                                                                int iA00 = C66z.A00(num3);
                                                                if (num4 != null) {
                                                                    if (num4.intValue() == iA00) {
                                                                        if (c1291466p2.A0R != null) {
                                                                            if (c1291766s != null) {
                                                                                List list = c1291766s.A07;
                                                                                if (list != null) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            if (interfaceC164947n13 != null) {
                                                                interfaceC164947n13.markerPoint(i13, "fetch_full_meta_for_eb_start");
                                                            }
                                                            ((C1290566f) AbstractC99344kW.A02.getValue()).A01(c1290166a3, c4kv5, j7).A04(new C54382R3h(c22i5, c1290166a3, interfaceC164187lj3, interfaceC164947n13, c1291466p2, c09370Kj3, file3, num2, str15, i13, j7));
                                                            return;
                                                        }
                                                        if (c1291766s != null) {
                                                        }
                                                        byte[] bArr2 = c1291766s.A0C;
                                                        byte[] bArr3 = c1291766s.A0A;
                                                        byte[] bArr4 = c1291766s.A0B;
                                                        long j8 = c1291766s.A03;
                                                        int i15 = c1291766s.A00;
                                                        c1291766s = new C1291766s(c1291766s.A04, str15, c1291766s.A06, c1291766s.A07, bArr2, bArr3, bArr4, c1291766s.A0D, i15, c1291766s.A02, c1291766s.A01, j8, c1291766s.A09, c1291766s.A08);
                                                    }
                                                }
                                                AbstractC99344kW.A05(c22i5, interfaceC164187lj3, interfaceC164947n13, new C1290466e(uri3, uri4, null, c1291766s, c1291466p2, num2, c1291466p2.A0F, false), "handleMetaDataAferEncryptedBackup", null, i13);
                                            }
                                        };
                                    } else {
                                        if (!z3) {
                                        }
                                        if (interfaceC164947n12 != null) {
                                            interfaceC164947n12.markerPoint((int) j32, "metadata_eb_query_start");
                                        }
                                        bts = (BTS) AbstractC157677aR.A00.get(str14);
                                        if (bts == null) {
                                            AbstractC157677aR.A00(c22i2, bts, c1290166a2, interfaceC164947n12, c1291466p, c4kv4, j32);
                                        } else {
                                            C22I c22i5 = new C22I();
                                            C1XD c1xd = new C1XD(c4kv4);
                                            if (interfaceC164947n12 != null) {
                                                interfaceC164947n12.markerPoint((int) j32, "eb_status_start");
                                            }
                                            C59010Tgh c59010Tgh = new C59010Tgh(c22i5, interfaceC164947n12, str14, 1, j32);
                                            InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c1xd, 0);
                                            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P2, c59010Tgh);
                                            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P2, new C56257Rz9(c1xd, mailboxFutureImplA06, 0), false);
                                            c22i5.A04(new C54378R3d(c22i2, c1290166a2, interfaceC164947n12, c1291466p, c4kv4, j32));
                                        }
                                        final C22I c22i42 = c22i;
                                        c54383R3i = new C48Y() { // from class: X.66t
                                            /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
                                            
                                                if (r3.isEmpty() == false) goto L30;
                                             */
                                            /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
                                            @Override // p000X.C48Y
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                            */
                                            public /* bridge */ /* synthetic */ void Ct4(Object obj) {
                                                String str15 = (String) obj;
                                                ScheduledExecutorService scheduledExecutorService2 = AbstractC99344kW.A01;
                                                InterfaceC164187lj interfaceC164187lj3 = interfaceC164187lj22;
                                                C22I c22i52 = c22i42;
                                                C4KV c4kv5 = c4kv4;
                                                C1290166a c1290166a3 = c1290166a2;
                                                InterfaceC164947n1 interfaceC164947n13 = interfaceC164947n12;
                                                C09370Kj c09370Kj3 = c09370Kj2;
                                                File file3 = file22;
                                                long j7 = j32;
                                                Uri uri3 = uriA002;
                                                Uri uri4 = uriA032;
                                                C1291466p c1291466p2 = c1291466p;
                                                C1291766s c1291766s = c1291766sA012;
                                                Integer num2 = str15 != null ? C0RG.A01 : C0RG.A00;
                                                int i13 = (int) j7;
                                                if (str15 != null) {
                                                    if (c1291466p2.A03 != AbstractC1291666r.A00(C0RG.A15)) {
                                                        int i14 = c1291466p2.A02;
                                                        Integer num3 = C0RG.A0C;
                                                        if (i14 != AbstractC1291566q.A00(num3)) {
                                                            if (i14 == AbstractC1291566q.A00(C0RG.A01)) {
                                                                Integer num4 = c1291466p2.A07;
                                                                int iA00 = C66z.A00(num3);
                                                                if (num4 != null) {
                                                                    if (num4.intValue() == iA00) {
                                                                        if (c1291466p2.A0R != null) {
                                                                            if (c1291766s != null) {
                                                                                List list = c1291766s.A07;
                                                                                if (list != null) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            if (interfaceC164947n13 != null) {
                                                                interfaceC164947n13.markerPoint(i13, "fetch_full_meta_for_eb_start");
                                                            }
                                                            ((C1290566f) AbstractC99344kW.A02.getValue()).A01(c1290166a3, c4kv5, j7).A04(new C54382R3h(c22i52, c1290166a3, interfaceC164187lj3, interfaceC164947n13, c1291466p2, c09370Kj3, file3, num2, str15, i13, j7));
                                                            return;
                                                        }
                                                        if (c1291766s != null) {
                                                        }
                                                        byte[] bArr2 = c1291766s.A0C;
                                                        byte[] bArr3 = c1291766s.A0A;
                                                        byte[] bArr4 = c1291766s.A0B;
                                                        long j8 = c1291766s.A03;
                                                        int i15 = c1291766s.A00;
                                                        c1291766s = new C1291766s(c1291766s.A04, str15, c1291766s.A06, c1291766s.A07, bArr2, bArr3, bArr4, c1291766s.A0D, i15, c1291766s.A02, c1291766s.A01, j8, c1291766s.A09, c1291766s.A08);
                                                    }
                                                }
                                                AbstractC99344kW.A05(c22i52, interfaceC164187lj3, interfaceC164947n13, new C1290466e(uri3, uri4, null, c1291766s, c1291466p2, num2, c1291466p2.A0F, false), "handleMetaDataAferEncryptedBackup", null, i13);
                                            }
                                        };
                                    }
                                    if (z) {
                                        c22i2.A03();
                                    } else {
                                        if (interfaceC164947n12 != null) {
                                        }
                                        bts = (BTS) AbstractC157677aR.A00.get(str14);
                                        if (bts == null) {
                                        }
                                    }
                                    final C22I c22i422 = c22i;
                                    c54383R3i = new C48Y() { // from class: X.66t
                                        /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
                                        
                                            if (r3.isEmpty() == false) goto L30;
                                         */
                                        /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
                                        @Override // p000X.C48Y
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public /* bridge */ /* synthetic */ void Ct4(Object obj) {
                                            String str15 = (String) obj;
                                            ScheduledExecutorService scheduledExecutorService2 = AbstractC99344kW.A01;
                                            InterfaceC164187lj interfaceC164187lj3 = interfaceC164187lj22;
                                            C22I c22i52 = c22i422;
                                            C4KV c4kv5 = c4kv4;
                                            C1290166a c1290166a3 = c1290166a2;
                                            InterfaceC164947n1 interfaceC164947n13 = interfaceC164947n12;
                                            C09370Kj c09370Kj3 = c09370Kj2;
                                            File file3 = file22;
                                            long j7 = j32;
                                            Uri uri3 = uriA002;
                                            Uri uri4 = uriA032;
                                            C1291466p c1291466p2 = c1291466p;
                                            C1291766s c1291766s = c1291766sA012;
                                            Integer num2 = str15 != null ? C0RG.A01 : C0RG.A00;
                                            int i13 = (int) j7;
                                            if (str15 != null) {
                                                if (c1291466p2.A03 != AbstractC1291666r.A00(C0RG.A15)) {
                                                    int i14 = c1291466p2.A02;
                                                    Integer num3 = C0RG.A0C;
                                                    if (i14 != AbstractC1291566q.A00(num3)) {
                                                        if (i14 == AbstractC1291566q.A00(C0RG.A01)) {
                                                            Integer num4 = c1291466p2.A07;
                                                            int iA00 = C66z.A00(num3);
                                                            if (num4 != null) {
                                                                if (num4.intValue() == iA00) {
                                                                    if (c1291466p2.A0R != null) {
                                                                        if (c1291766s != null) {
                                                                            List list = c1291766s.A07;
                                                                            if (list != null) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        if (interfaceC164947n13 != null) {
                                                            interfaceC164947n13.markerPoint(i13, "fetch_full_meta_for_eb_start");
                                                        }
                                                        ((C1290566f) AbstractC99344kW.A02.getValue()).A01(c1290166a3, c4kv5, j7).A04(new C54382R3h(c22i52, c1290166a3, interfaceC164187lj3, interfaceC164947n13, c1291466p2, c09370Kj3, file3, num2, str15, i13, j7));
                                                        return;
                                                    }
                                                    if (c1291766s != null) {
                                                    }
                                                    byte[] bArr2 = c1291766s.A0C;
                                                    byte[] bArr3 = c1291766s.A0A;
                                                    byte[] bArr4 = c1291766s.A0B;
                                                    long j8 = c1291766s.A03;
                                                    int i15 = c1291766s.A00;
                                                    c1291766s = new C1291766s(c1291766s.A04, str15, c1291766s.A06, c1291766s.A07, bArr2, bArr3, bArr4, c1291766s.A0D, i15, c1291766s.A02, c1291766s.A01, j8, c1291766s.A09, c1291766s.A08);
                                                }
                                            }
                                            AbstractC99344kW.A05(c22i52, interfaceC164187lj3, interfaceC164947n13, new C1290466e(uri3, uri4, null, c1291766s, c1291466p2, num2, c1291466p2.A0F, false), "handleMetaDataAferEncryptedBackup", null, i13);
                                        }
                                    };
                                } else {
                                    z = false;
                                    if (interfaceC164947n12 != null) {
                                    }
                                    if (!c1290166a2.A09) {
                                    }
                                    if (z) {
                                    }
                                    final C22I c22i4222 = c22i;
                                    c54383R3i = new C48Y() { // from class: X.66t
                                        /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
                                        
                                            if (r3.isEmpty() == false) goto L30;
                                         */
                                        /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
                                        @Override // p000X.C48Y
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public /* bridge */ /* synthetic */ void Ct4(Object obj) {
                                            String str15 = (String) obj;
                                            ScheduledExecutorService scheduledExecutorService2 = AbstractC99344kW.A01;
                                            InterfaceC164187lj interfaceC164187lj3 = interfaceC164187lj22;
                                            C22I c22i52 = c22i4222;
                                            C4KV c4kv5 = c4kv4;
                                            C1290166a c1290166a3 = c1290166a2;
                                            InterfaceC164947n1 interfaceC164947n13 = interfaceC164947n12;
                                            C09370Kj c09370Kj3 = c09370Kj2;
                                            File file3 = file22;
                                            long j7 = j32;
                                            Uri uri3 = uriA002;
                                            Uri uri4 = uriA032;
                                            C1291466p c1291466p2 = c1291466p;
                                            C1291766s c1291766s = c1291766sA012;
                                            Integer num2 = str15 != null ? C0RG.A01 : C0RG.A00;
                                            int i13 = (int) j7;
                                            if (str15 != null) {
                                                if (c1291466p2.A03 != AbstractC1291666r.A00(C0RG.A15)) {
                                                    int i14 = c1291466p2.A02;
                                                    Integer num3 = C0RG.A0C;
                                                    if (i14 != AbstractC1291566q.A00(num3)) {
                                                        if (i14 == AbstractC1291566q.A00(C0RG.A01)) {
                                                            Integer num4 = c1291466p2.A07;
                                                            int iA00 = C66z.A00(num3);
                                                            if (num4 != null) {
                                                                if (num4.intValue() == iA00) {
                                                                    if (c1291466p2.A0R != null) {
                                                                        if (c1291766s != null) {
                                                                            List list = c1291766s.A07;
                                                                            if (list != null) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        if (interfaceC164947n13 != null) {
                                                            interfaceC164947n13.markerPoint(i13, "fetch_full_meta_for_eb_start");
                                                        }
                                                        ((C1290566f) AbstractC99344kW.A02.getValue()).A01(c1290166a3, c4kv5, j7).A04(new C54382R3h(c22i52, c1290166a3, interfaceC164187lj3, interfaceC164947n13, c1291466p2, c09370Kj3, file3, num2, str15, i13, j7));
                                                        return;
                                                    }
                                                    if (c1291766s != null) {
                                                    }
                                                    byte[] bArr2 = c1291766s.A0C;
                                                    byte[] bArr3 = c1291766s.A0A;
                                                    byte[] bArr4 = c1291766s.A0B;
                                                    long j8 = c1291766s.A03;
                                                    int i15 = c1291766s.A00;
                                                    c1291766s = new C1291766s(c1291766s.A04, str15, c1291766s.A06, c1291766s.A07, bArr2, bArr3, bArr4, c1291766s.A0D, i15, c1291766s.A02, c1291766s.A01, j8, c1291766s.A09, c1291766s.A08);
                                                }
                                            }
                                            AbstractC99344kW.A05(c22i52, interfaceC164187lj3, interfaceC164947n13, new C1290466e(uri3, uri4, null, c1291766s, c1291466p2, num2, c1291466p2.A0F, false), "handleMetaDataAferEncryptedBackup", null, i13);
                                        }
                                    };
                                }
                            }
                        } else {
                            File file3 = new File(path2);
                            if (!file3.isFile() || !file3.exists()) {
                            }
                        }
                        c22i2.A04(c54381R3g);
                        c54381R3g = c54383R3i;
                        c22i2.A04(c54381R3g);
                    }
                    size = -1;
                    c1291466p.A01 = -1;
                    c1291466p.A00 = size;
                    final InterfaceC164187lj interfaceC164187lj222 = interfaceC164187lj;
                    interfaceC164187lj222.CEJ(c1291466p, null);
                    interfaceC164947n12 = interfaceC164947n1;
                    int i922 = i;
                    AbstractC99344kW.A07(interfaceC164947n12, c1291466p, i922);
                    if (interfaceC164947n12 != null) {
                    }
                    final long j322 = j;
                    final C1291766s c1291766sA0122 = AbstractC99344kW.A01(c1290166a2, interfaceC164947n12, c1291466p, j322);
                    final C09370Kj c09370Kj22 = c09370KjA0A;
                    final Uri uriA0022 = AbstractC99344kW.A00(c09370Kj22, c1291466p.A0G);
                    C143006mP c143006mP22 = C143006mP.A00;
                    final File file222 = fileA00;
                    final Uri uriA0322 = c143006mP22.A03(uriA0022, c1290166a2, c1291466p, file222, null);
                    str5 = c1291466p.A0J;
                    if (str5 != null) {
                    }
                    c22i2.A04(c54381R3g);
                }

                @Override // p000X.InterfaceC55862RrG
                public void CIf(String str5) {
                    C24750yX.A0G(str5, 0);
                    InterfaceC164947n1 interfaceC164947n12 = interfaceC164947n1;
                    if (interfaceC164947n12 != null) {
                        int i2 = i;
                        interfaceC164947n12.markerAnnotate(i2, "is_optimistic_send", 1);
                        interfaceC164947n12.markerPoint(i2, "optimistic_send_file_path_retrieved");
                    }
                    ScheduledExecutorService scheduledExecutorService2 = AbstractC99344kW.A01;
                    Uri uriA042 = C24750yX.A0W("file://", 1, str5) ? C0C4.A04(str5) : Uri.fromFile(AnonymousClass001.A0G(str5));
                    C24750yX.A0F(uriA042);
                    if (AbstractC18130li.A0V(str5, "persistent", false)) {
                        Context context2 = context;
                        String str6 = str;
                        Uri uri2 = uri;
                        C24750yX.A0G(uriA042, 3);
                        C143006mP.A02(context2, uri2, uriA042, str6);
                    }
                    AbstractC99344kW.A05(c22i, interfaceC164187lj, interfaceC164947n12, new C1290466e(uriA042, uriA042, null, null, null, C0RG.A00, null, false), "onOptimisticSendFilePathRetrieved", null, i);
                }
            };
            if (str2 == null || !c1290166a.A0D) {
                c1290566f.A02(c1290166a, interfaceC164947n1, interfaceC55862RrG, c4kv, str2, str3, scheduledExecutorService, j);
            } else {
                C51763P0z c51763P0zA00 = C189428w8.A00.A00(new C9HM(str, j));
                if (c51763P0zA00 != null) {
                    String queryParameter = uri.getQueryParameter(TraceFieldType.ContentType);
                    Integer numA0e = queryParameter != null ? AbstractC18180ln.A0e(queryParameter) : null;
                    Integer[] numArrA00 = C0RG.A00(6);
                    int length = numArrA00.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        Integer num2 = numArrA00[i2];
                        int iA00 = AbstractC1291566q.A00(num2);
                        if (numA0e == null || iA00 != numA0e.intValue()) {
                            i2++;
                        } else {
                            if (num2 == null || c51763P0zA00.A0E || (num = c51763P0zA00.A00) == null) {
                                break;
                            }
                            if (interfaceC164947n1 != null) {
                                interfaceC164947n1.markerPoint(i, "handle_metadata_in_cache");
                            }
                            C143006mP c143006mP = C143006mP.A00;
                            int iA002 = AbstractC1291566q.A00(num2);
                            String str5 = c51763P0zA00.A06;
                            Map map = c51763P0zA00.A0C;
                            byte[] bArr2 = (map == null || (c51762P0y2 = (C51762P0y) AbstractC93744aC.A0h(map, iA002)) == null) ? null : c51762P0y2.A09;
                            int iIntValue = num.intValue();
                            if (map == null || (c51762P0y = (C51762P0y) AbstractC93744aC.A0h(map, iA002)) == null) {
                                bArr = null;
                                if (map == null) {
                                    str4 = null;
                                    uriA04 = c143006mP.A04(null, c1290166a, fileA00, str5, str4, c51763P0zA00.A0B, c51763P0zA00.A08, bArr2, bArr, iA002, iIntValue);
                                    if (uriA04 != null || (path = uriA04.getPath()) == null) {
                                        C1290766h c1290766h = new C1290766h(c4kv);
                                        Long lValueOf = Long.valueOf(j);
                                        R5O r5o = new R5O(uriA04, c1290166a, interfaceC164947n1, interfaceC55862RrG, c1290566f, c51763P0zA00, c4kv, num2, str2, str3, scheduledExecutorService, i, j);
                                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c1290766h, 2);
                                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new S0J(c1290766h, r5o, mailboxFutureImplA04, lValueOf, str2, str3, 0));
                                    } else {
                                        File fileA0G = AnonymousClass001.A0G(path);
                                        if (fileA0G.isFile() && fileA0G.exists()) {
                                            if (interfaceC164947n1 != null) {
                                                interfaceC164947n1.markerPoint(i, "metadata_local_file_existed");
                                            }
                                            interfaceC55862RrG.CIf(path);
                                        }
                                    }
                                }
                            } else {
                                bArr = c51762P0y.A0A;
                            }
                            C51762P0y c51762P0y3 = (C51762P0y) AbstractC93744aC.A0h(map, iA002);
                            if (c51762P0y3 != null) {
                                str4 = c51762P0y3.A06;
                            }
                            uriA04 = c143006mP.A04(null, c1290166a, fileA00, str5, str4, c51763P0zA00.A0B, c51763P0zA00.A08, bArr2, bArr, iA002, iIntValue);
                            if (uriA04 != null) {
                                C1290766h c1290766h2 = new C1290766h(c4kv);
                                Long lValueOf2 = Long.valueOf(j);
                                R5O r5o2 = new R5O(uriA04, c1290166a, interfaceC164947n1, interfaceC55862RrG, c1290566f, c51763P0zA00, c4kv, num2, str2, str3, scheduledExecutorService, i, j);
                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c1290766h2, 2);
                                MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
                                C18P.A19(mailboxFutureImplA042, interfaceExecutorC879147rA0P2, new S0J(c1290766h2, r5o2, mailboxFutureImplA042, lValueOf2, str2, str3, 0));
                            }
                        }
                    }
                    c1290566f.A02(c1290166a, interfaceC164947n1, interfaceC55862RrG, c4kv, str2, str3, scheduledExecutorService, j);
                }
            }
        }
        c22i.A04(new C48Y() { // from class: X.66n
            @Override // p000X.C48Y
            public /* bridge */ /* synthetic */ void Ct4(Object obj) {
                String path2;
                C1291966u c1291966u = (C1291966u) obj;
                final InterfaceC164947n1 interfaceC164947n12 = interfaceC164947n1;
                if (interfaceC164947n12 != null) {
                    interfaceC164947n12.markerPoint(i, "metadata_processed");
                }
                final C1290466e c1290466e2 = c1291966u != null ? c1291966u.A00 : null;
                if (interfaceC164947n12 != null) {
                    interfaceC164947n12.markerPoint(i, (c1290466e2 == null || !c1290466e2.A07) ? "metadata_invalid" : "metadata_valid");
                }
                interfaceC164187lj.CFS(c1290466e2, c1291966u != null ? c1291966u.A01 : null);
                if (c1290466e2 != null) {
                    Uri uri2 = c1290466e2.A01;
                    if (uri2 != null) {
                        uri2.getPath();
                    }
                    if (c1290466e2.A07 && (uri2 == null || (path2 = uri2.getPath()) == null || !AbstractC18130li.A0V(path2, "staging", false))) {
                        C1290366d c1290366d = C1290366d.A01;
                        C66c c66c = r5;
                        synchronized (c1290366d) {
                            C1290366d.A00.put(c66c, c1290466e2);
                        }
                    }
                }
                final int i3 = i;
                C1290166a c1290166a2 = c1290166a;
                ScheduledExecutorService scheduledExecutorService2 = AbstractC99344kW.A01;
                if (interfaceC164947n12 != null) {
                    final long jCurrentMonotonicTimestampNanos = interfaceC164947n12.currentMonotonicTimestampNanos();
                    AbstractC99344kW.A01.schedule(new Runnable() { // from class: X.670
                        public static final String __redex_internal_original_name = "MediaManager$maybeEndMarkerAfterDelay$1";

                        /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            String str6;
                            short s;
                            Uri uri3;
                            String path3;
                            C1290466e c1290466e3 = c1290466e2;
                            File file2 = null;
                            if (c1290466e3 == null || (uri3 = c1290466e3.A00) == null || (path3 = uri3.getPath()) == null) {
                                str6 = c1290466e3 == null ? "metadata is null" : "file is null";
                            } else {
                                file2 = new File(path3);
                                if (file2.exists()) {
                                    if (!file2.isFile()) {
                                        str6 = "not a file";
                                    }
                                    ScheduledExecutorService scheduledExecutorService3 = AbstractC99344kW.A01;
                                    InterfaceC164947n1 interfaceC164947n13 = interfaceC164947n12;
                                    int i4 = i3;
                                    if (file2 == null && file2.exists()) {
                                        s = 2;
                                        if (!file2.isFile()) {
                                        }
                                    } else {
                                        s = 3;
                                    }
                                    AbstractC99344kW.A08(interfaceC164947n13, Long.valueOf(jCurrentMonotonicTimestampNanos), i4, s);
                                }
                                str6 = "local file not existed";
                            }
                            interfaceC164947n12.markerAnnotate(i3, "fail_reason", str6);
                            ScheduledExecutorService scheduledExecutorService32 = AbstractC99344kW.A01;
                            InterfaceC164947n1 interfaceC164947n132 = interfaceC164947n12;
                            int i42 = i3;
                            if (file2 == null) {
                                s = 3;
                            }
                            AbstractC99344kW.A08(interfaceC164947n132, Long.valueOf(jCurrentMonotonicTimestampNanos), i42, s);
                        }
                    }, c1290166a2.A03, TimeUnit.MILLISECONDS);
                }
            }
        });
    }

    public static final void A05(C22I c22i, InterfaceC164187lj interfaceC164187lj, InterfaceC164947n1 interfaceC164947n1, C1290466e c1290466e, String str, String str2, int i) {
        try {
            c22i.A05(new C1291966u(c1290466e, str2));
        } catch (NullPointerException unused) {
            String strA0x = AbstractC10760Rg.A0x("Failed to return metadata: callsite: ", str, ", errorMsg: ", str2);
            if (interfaceC164947n1 != null) {
                interfaceC164947n1.markerAnnotate(i, "error", strA0x);
            }
            A06(interfaceC164947n1, i, (short) 3);
            interfaceC164187lj.CEJ(null, strA0x);
        }
    }

    public static final void A06(InterfaceC164947n1 interfaceC164947n1, int i, short s) {
        if (interfaceC164947n1 != null && interfaceC164947n1.isMarkerOn(i)) {
            interfaceC164947n1.markerEnd(i, s);
        }
        A00.remove(Integer.valueOf(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A07(InterfaceC164947n1 interfaceC164947n1, C1291466p c1291466p, int i) {
        int iIntValue;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Boolean bool;
        Integer num;
        boolean zBooleanValue = false;
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerAnnotate(i, "is_metadata_empty", c1291466p == null);
        }
        if (c1291466p != null) {
            int i2 = c1291466p.A02;
            if (interfaceC164947n1 != null) {
                interfaceC164947n1.markerAnnotate(i, TraceFieldType.ContentType, i2);
            }
            Integer num2 = c1291466p.A07;
            iIntValue = num2 != null ? num2.intValue() : C66z.A00(C0RG.A00);
        }
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerAnnotate(i, "media_type", iIntValue);
            interfaceC164947n1.markerAnnotate(i, "xma_content_type", (c1291466p == null || (num = c1291466p.A08) == null) ? 0 : num.intValue());
            interfaceC164947n1.markerAnnotate(i, "mime_type", c1291466p != null ? c1291466p.A0F : null);
            interfaceC164947n1.markerAnnotate(i, "is_legacy_attachment", c1291466p != null ? c1291466p.A0N : false);
            interfaceC164947n1.markerAnnotate(i, "scan_lengths", c1291466p != null ? c1291466p.A0K : null);
            interfaceC164947n1.markerAnnotate(i, "receiver_fetch_id", c1291466p != null ? c1291466p.A0J : null);
            interfaceC164947n1.markerAnnotate(i, "mcd_attachment_type", c1291466p != null ? c1291466p.A03 : AbstractC1291666r.A00(C0RG.A00));
            if (c1291466p != null && (bool = c1291466p.A06) != null) {
                zBooleanValue = bool.booleanValue();
            }
            interfaceC164947n1.markerAnnotate(i, "has_cutover_message", zBooleanValue);
            interfaceC164947n1.markerAnnotate(i, "from", "database");
        }
        if (c1291466p != null && c1291466p.A02 == AbstractC1291566q.A00(C0RG.A01) && c1291466p.A0K != null && interfaceC164947n1 != null) {
            interfaceC164947n1.markerAnnotate(i, "pjpeg-preview-bytes-requested", c1291466p.A01);
            interfaceC164947n1.markerAnnotate(i, "pjpeg-preview-scan-number", c1291466p.A00);
        }
        String str6 = ConstantsKt.CAMERA_ID_BACK;
        if (interfaceC164947n1 != null) {
            if (c1291466p != null) {
                byte[] bArr = c1291466p.A0R;
                str = ConstantsKt.CAMERA_ID_BACK;
                if (bArr == null) {
                    str = ConstantsKt.CAMERA_ID_FRONT;
                }
            }
            interfaceC164947n1.markerAnnotate(i, "has_sidecar", str);
            if (c1291466p != null) {
                byte[] bArr2 = c1291466p.A0Q;
                str2 = ConstantsKt.CAMERA_ID_BACK;
                if (bArr2 == null) {
                    str2 = ConstantsKt.CAMERA_ID_FRONT;
                }
            }
            interfaceC164947n1.markerAnnotate(i, "has_plaintext_hash", str2);
            if (c1291466p != null) {
                byte[] bArr3 = c1291466p.A0O;
                str3 = ConstantsKt.CAMERA_ID_BACK;
                if (bArr3 == null) {
                    str3 = ConstantsKt.CAMERA_ID_FRONT;
                }
            }
            interfaceC164947n1.markerAnnotate(i, "has_file_enc", str3);
            if (c1291466p != null) {
                byte[] bArr4 = c1291466p.A0P;
                str4 = ConstantsKt.CAMERA_ID_BACK;
                if (bArr4 == null) {
                    str4 = ConstantsKt.CAMERA_ID_FRONT;
                }
            }
            interfaceC164947n1.markerAnnotate(i, "has_media_key", str4);
            if (c1291466p != null) {
                Long l = c1291466p.A0A;
                str5 = ConstantsKt.CAMERA_ID_BACK;
                if (l == null) {
                    str5 = ConstantsKt.CAMERA_ID_FRONT;
                }
            }
            interfaceC164947n1.markerAnnotate(i, "has_media_key_timestamp", str5);
            if (c1291466p == null || c1291466p.A0C == null) {
                str6 = ConstantsKt.CAMERA_ID_FRONT;
            }
            interfaceC164947n1.markerAnnotate(i, "has_direct_path", str6);
        }
    }

    public static final void A08(InterfaceC164947n1 interfaceC164947n1, Long l, int i, short s) {
        if (interfaceC164947n1 != null) {
            ConcurrentHashMap concurrentHashMap = A00;
            Integer numValueOf = Integer.valueOf(i);
            Number number = (Number) concurrentHashMap.get(numValueOf);
            if ((number == null || number.shortValue() != 2) && interfaceC164947n1.isMarkerOn(i)) {
                if (l != null) {
                    interfaceC164947n1.markerEnd(i, s, l.longValue(), TimeUnit.NANOSECONDS);
                } else {
                    interfaceC164947n1.markerEnd(i, s);
                }
                concurrentHashMap.remove(numValueOf);
            }
        }
    }
}
