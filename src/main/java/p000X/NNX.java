package p000X;

import android.net.Uri;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bugreporter.core.model.BugReport;
import com.facebook.bugreporter.core.model.BugReportExtraData;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.common.util.TriState;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.storage.cask.fbapps.FBCask;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import com.meta.flytrap.attachment.model.AttachmentCounter;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NNX {
    public final C0M4 A00 = AbstractC93734aB.A0b();
    public final C273418w A01 = C273518x.A00(132461);
    public final C273418w A06 = C273318u.A00(66263);
    public final C273418w A02 = C273518x.A00(132418);
    public final C273418w A03 = C273518x.A00(132460);
    public final C273418w A05 = C273518x.A00(16960);
    public final C273418w A04 = C273518x.A00(131131);

    public static final MQA A00(File file, String str) throws IOException {
        C24750yX.A0G(str, 1);
        File fileA0F = AnonymousClass001.A0F(file, str);
        if (!fileA0F.exists()) {
            fileA0F.createNewFile();
        }
        FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileA0F);
        Uri uriFromFile = Uri.fromFile(fileA0F);
        C24750yX.A0C(uriFromFile);
        MQA mqa = new MQA();
        mqa.A00 = uriFromFile;
        mqa.A01 = fileOutputStreamA0b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mqa;
    }

    public static final File A01(FbUserSession fbUserSession, NNX nnx) {
        AbstractC44810L6p.A1K(C18N.A0N(nnx.A00), 36310581238825622L);
        File fileA02 = ((FBCask) C273418w.A0D(nnx.A04)).A02(fbUserSession, 1430998545);
        if (!fileA02.exists()) {
            fileA02.mkdirs();
        }
        return fileA02;
    }

    public static final String A02() {
        byte[] bArr = new byte[15];
        AbstractC44811L6q.A1T(bArr);
        String strA0n = AbstractC44811L6q.A0n(bArr, 0);
        int iA01 = ECH.A01(strA0n);
        int i = 0;
        boolean z = false;
        while (i <= iA01) {
            int i2 = iA01;
            if (!z) {
                i2 = i;
            }
            boolean zA1K = AbstractC93764aE.A1K(strA0n, i2);
            if (z) {
                if (!zA1K) {
                    break;
                }
                iA01--;
            } else if (zA1K) {
                i++;
            } else {
                z = true;
            }
        }
        return AbstractC93754aD.A0o(iA01, i, strA0n);
    }

    public final long A03() {
        long jNanoTime;
        File fileA01 = A01(C1BN.A03(), this);
        do {
            jNanoTime = System.nanoTime();
        } while (AnonymousClass001.A0F(fileA01, String.valueOf(jNanoTime)).exists());
        return jNanoTime;
    }

    public final File A04(long j) {
        FbUserSession fbUserSessionA03 = C1BN.A03();
        C0M4 c0m4 = this.A00;
        int i = C18N.A1X(C18N.A0N(c0m4), 36314021504950318L) ? 1019706016 : 854604985;
        AbstractC44810L6p.A1K(C18N.A0N(c0m4), 36310581238825622L);
        return AbstractC47093McB.A00(((FBCask) C273418w.A0D(this.A04)).A01(fbUserSessionA03, i), String.valueOf(j));
    }

    public void A05(BugReport bugReport) {
        int iA06;
        C24750yX.A0G(bugReport, 0);
        long j = bugReport.A06;
        FbUserSession fbUserSessionA03 = C1BN.A03();
        C0M4 c0m4 = this.A01.A00;
        NMI nmiA0D = AbstractC44813L6s.A0D(c0m4);
        EventBuilder eventBuilderMarkEventBuilder = C273418w.A0C(nmiA0D.A00).markEventBuilder(30539800, "persist_start");
        FN1 fn1 = bugReport.A0B;
        if (fn1 == null) {
            fn1 = FN1.A08;
        }
        eventBuilderMarkEventBuilder.annotate(Property.SYMBOL_Z_ORDER_SOURCE, fn1.description).annotate("bug_report_id", bugReport.A06).report();
        C273418w.A0C(nmiA0D.A00).markerStart(30539783, (int) (bugReport.A06 % 1000000));
        C0M4 c0m42 = this.A02.A00;
        ((C48409N3p) c0m42.get()).A00(j, "persist_bug_report");
        C0M4 c0m43 = this.A03.A00;
        C48670NFy c48670NFy = (C48670NFy) c0m43.get();
        FN1 fn12 = bugReport.A0B;
        if (fn12 == null) {
            fn12 = FN1.A08;
        }
        String strA04 = C24750yX.A04(fn12.name());
        String strValueOf = String.valueOf(j);
        String str = bugReport.A0Y;
        C24750yX.A0G(fbUserSessionA03, 0);
        int iA00 = C48670NFy.A00(strValueOf);
        C0M4 c0m44 = c48670NFy.A00.A00;
        C46216Lu1 c46216Lu1 = (C46216Lu1) c0m44.get();
        c46216Lu1.A05(AbstractC93744aC.A0O(c46216Lu1.A00), strA04, iA00);
        if (str != null) {
            C46216Lu1 c46216Lu12 = (C46216Lu1) c0m44.get();
            UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(c46216Lu12.A00);
            userFlowLoggerA0O.flowAnnotate(L7G.A00(c46216Lu12, userFlowLoggerA0O, iA00), "client_server_join_key", str);
        }
        String path = bugReport.A09.getPath();
        if (path == null) {
            ((C48409N3p) c0m42.get()).A04(j, "persist_bug_report_failed", "bugReportDirectoryUri.path == null");
            ((C48670NFy) c0m43.get()).A01(strValueOf, "bugReportDirectoryUri.path == null", false);
            return;
        }
        File fileA0G = AnonymousClass001.A0G(path);
        try {
            try {
                MQA mqaA00 = A00(fileA0G, "SerializedBugReport");
                try {
                    NOW now = new NOW();
                    now.A00 = 1;
                    now.A07 = null;
                    now.A04 = 0;
                    now.A08 = new int[16];
                    now.A01 = 0;
                    now.A06 = false;
                    now.A03 = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
                    byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                    now.A05 = byteBufferAllocate;
                    Uri uri = bugReport.A09;
                    C49351Nmb c49351Nmb = C49351Nmb.A00;
                    int iAUv = uri == null ? 0 : c49351Nmb.AUv(now, uri);
                    int iA062 = now.A06(bugReport.A0c);
                    Uri uri2 = bugReport.A08;
                    int iAUv2 = uri2 == null ? 0 : c49351Nmb.AUv(now, uri2);
                    int iA08 = now.A08(bugReport.A0J);
                    int iA082 = now.A08(bugReport.A0K);
                    int iA063 = now.A06(bugReport.A0m);
                    int iA064 = now.A06(bugReport.A0W);
                    int iA065 = now.A06(bugReport.A0d);
                    int iA066 = now.A06(bugReport.A0h);
                    int iA067 = now.A06(bugReport.A0U);
                    int iA068 = now.A06(bugReport.A0V);
                    int iA069 = now.A06(bugReport.A0g);
                    int iA0610 = now.A06(bugReport.A0l);
                    int iA0611 = now.A06(bugReport.A0k);
                    FN1 fn13 = bugReport.A0B;
                    if (fn13 != null) {
                        String strName = fn13.name();
                        iA06 = now.A06((strName == null || "UNSET_OR_UNRECOGNIZED_ENUM_VALUE".equals(strName)) ? null : strName.toUpperCase(Locale.US));
                    } else {
                        iA06 = 0;
                    }
                    int iA0612 = now.A06(bugReport.A0a);
                    int iA083 = now.A08(bugReport.A0I);
                    int iA0613 = now.A06(bugReport.A11);
                    int iA0614 = now.A06(bugReport.A0S);
                    int iA0615 = now.A06(bugReport.A10);
                    int iA0616 = now.A06(bugReport.A0T);
                    int iA0617 = now.A06(bugReport.A0Z);
                    int iA0618 = now.A06(bugReport.A0i);
                    int iA0619 = now.A06(bugReport.A0n);
                    int iA0620 = now.A06(bugReport.A0z);
                    int iA0621 = now.A06(bugReport.A0q);
                    int iA0622 = now.A06(bugReport.A0r);
                    int iA0623 = now.A06(bugReport.A0u);
                    int iA0624 = now.A06(bugReport.A0s);
                    int iA0625 = now.A06(bugReport.A0t);
                    BugReportExtraData bugReportExtraData = bugReport.A0A;
                    int iAUv3 = bugReportExtraData == null ? 0 : C49349NmZ.A00.AUv(now, bugReportExtraData);
                    int iA084 = now.A08(bugReport.A0L);
                    int iA0626 = now.A06(bugReport.A0e);
                    int iA0627 = now.A06(bugReport.A0j);
                    int iA0628 = now.A06(bugReport.A0f);
                    int iA0629 = now.A06(bugReport.A0b);
                    int iA0630 = now.A06(bugReport.A0v);
                    int iA0631 = now.A06(bugReport.A0w);
                    int iA0632 = now.A06(bugReport.A0y);
                    int iA0633 = now.A06(bugReport.A0x);
                    Boolean bool = bugReport.A0R;
                    int iAUv4 = bool == null ? 0 : C49350Nma.A00.AUv(now, bool);
                    int iA0634 = now.A06(bugReport.A0X);
                    int iA0635 = now.A06(bugReport.A0Y);
                    int iA07 = now.A07(bugReport.A0G, false);
                    AttachmentCounter attachmentCounter = bugReport.A0M;
                    C49353Nmd c49353Nmd = C49353Nmd.A01;
                    int iAUv5 = attachmentCounter == null ? 0 : c49353Nmd.AUv(now, attachmentCounter);
                    AttachmentCounter attachmentCounter2 = bugReport.A0N;
                    int iAUv6 = attachmentCounter2 == null ? 0 : c49353Nmd.AUv(now, attachmentCounter2);
                    AttachmentCounter attachmentCounter3 = bugReport.A0O;
                    int iAUv7 = attachmentCounter3 == null ? 0 : c49353Nmd.AUv(now, attachmentCounter3);
                    AttachmentCounter attachmentCounter4 = bugReport.A0P;
                    int iAUv8 = attachmentCounter4 == null ? 0 : c49353Nmd.AUv(now, attachmentCounter4);
                    ImmutableList immutableList = bugReport.A0D;
                    C49352Nmc c49352Nmc = C49352Nmc.A01;
                    int iA05 = now.A05(c49352Nmc, immutableList);
                    int iA052 = now.A05(c49352Nmc, bugReport.A0H);
                    BugReportAttachment bugReportAttachment = bugReport.A0Q;
                    int iAUv9 = bugReportAttachment == null ? 0 : c49352Nmc.AUv(now, bugReportAttachment);
                    int iA053 = now.A05(MEW.A00, bugReport.A0E);
                    int iA054 = now.A05(MEV.A00, bugReport.A0C);
                    int iA055 = now.A05(MEX.A00, bugReport.A0F);
                    int iA0636 = now.A06(bugReport.A0p);
                    int iA0637 = now.A06(bugReport.A0o);
                    now.A09(85);
                    now.A0A(1, iAUv);
                    now.A0A(2, iA062);
                    now.A0A(3, iAUv2);
                    now.A0A(5, iA08);
                    now.A0A(6, iA082);
                    now.A0A(7, iA063);
                    now.A0A(8, iA064);
                    now.A0A(9, iA065);
                    now.A0A(10, iA066);
                    now.A0A(11, iA067);
                    now.A0A(12, iA068);
                    now.A0A(13, iA069);
                    now.A0A(14, iA0610);
                    now.A0A(15, iA0611);
                    now.A0A(17, iA06);
                    now.A0A(18, iA0612);
                    int i = bugReport.A03;
                    if (i != 0) {
                        NOW.A03(now, 4, 0);
                        NOW.A01(now, i);
                        NOW.A02(now, 19);
                    }
                    now.A0A(20, iA083);
                    now.A0A(21, iA0613);
                    now.A0A(22, iA0614);
                    now.A0A(23, iA0615);
                    now.A0B(24, bugReport.A14);
                    now.A0A(25, iA0616);
                    now.A0A(27, iA0617);
                    now.A0A(28, iA0618);
                    now.A0A(30, iA0619);
                    now.A0A(36, iA0620);
                    now.A0B(40, bugReport.A12);
                    now.A0A(41, iA0621);
                    now.A0C(bugReport.A05, 43);
                    now.A0A(44, iA0622);
                    now.A0A(45, iA0623);
                    now.A0A(46, iA0624);
                    now.A0A(47, iA0625);
                    now.A0A(49, iAUv3);
                    int i2 = bugReport.A02;
                    if (i2 != 0) {
                        NOW.A03(now, 4, 0);
                        NOW.A01(now, i2);
                        NOW.A02(now, 50);
                    }
                    int i3 = bugReport.A01;
                    if (i3 != 0) {
                        NOW.A03(now, 4, 0);
                        NOW.A01(now, i3);
                        NOW.A02(now, 51);
                    }
                    int i4 = bugReport.A00;
                    if (i4 != 0) {
                        NOW.A03(now, 4, 0);
                        NOW.A01(now, i4);
                        NOW.A02(now, 52);
                    }
                    now.A0A(53, iA084);
                    now.A0A(54, iA0626);
                    now.A0A(55, iA0627);
                    now.A0A(56, iA0628);
                    now.A0A(57, iA0629);
                    now.A0A(58, iA0630);
                    now.A0A(59, iA0631);
                    now.A0A(60, iA0632);
                    now.A0A(61, iA0633);
                    now.A0A(64, iAUv4);
                    now.A0B(65, bugReport.A15);
                    now.A0A(66, iA0634);
                    now.A0B(67, bugReport.A13);
                    now.A0C(bugReport.A06, 68);
                    now.A0A(69, iA0635);
                    now.A0A(70, iA07);
                    now.A0C(bugReport.A04, 71);
                    now.A0C(bugReport.A07, 72);
                    now.A0A(73, iAUv5);
                    now.A0A(74, iAUv6);
                    now.A0A(75, iAUv7);
                    now.A0A(76, iAUv8);
                    now.A0A(77, iA05);
                    now.A0A(78, iA052);
                    now.A0A(79, iAUv9);
                    now.A0A(80, iA053);
                    now.A0A(81, iA054);
                    now.A0A(82, iA055);
                    now.A0A(83, iA0636);
                    now.A0A(84, iA0637);
                    int iA04 = now.A04();
                    if (iA04 <= 0) {
                        throw AnonymousClass001.A0P("Failed to serialize bug report");
                    }
                    NOW.A03(now, now.A00, 8);
                    if ("FLAT".length() != 4) {
                        throw AnonymousClass001.A0J("FlatBuffers: file identifier must be length 4");
                    }
                    int i5 = 3;
                    do {
                        byte bCharAt = (byte) "FLAT".charAt(i5);
                        NOW.A03(now, 1, 0);
                        ByteBuffer byteBuffer = now.A05;
                        int i6 = now.A03 - 1;
                        now.A03 = i6;
                        byteBuffer.put(i6, bCharAt);
                        i5--;
                    } while (i5 >= 0);
                    NOW.A03(now, 4, 0);
                    NOW.A01(now, (AbstractC44814L6t.A02(now) - iA04) + 4);
                    now.A05.position(now.A03);
                    int i7 = now.A03;
                    byte[] bArr = new byte[AbstractC44814L6t.A02(now)];
                    now.A05.position(i7);
                    now.A05.get(bArr);
                    AbstractC112445Ot.A00(new ByteArrayInputStream(bArr), mqaA00.A01);
                    OutputStream outputStream = mqaA00.A01;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    AbstractC44813L6s.A0D(c0m4).A03(bugReport, Boolean.valueOf(fileA0G.exists()), null, Integer.parseInt(String.valueOf(fileA0G.length() / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED)), true);
                    ((C48409N3p) c0m42.get()).A00(j, "persist_bug_report_succeeded");
                    UserFlowLogger userFlowLoggerA0O2 = AbstractC93744aC.A0O(((C48409N3p) c0m42.get()).A00);
                    userFlowLoggerA0O2.flowEndSuccess(userFlowLoggerA0O2.generateFlowId(30554356, (int) (j % 1000000)));
                    ((C48670NFy) c0m43.get()).A01(strValueOf, null, true);
                } catch (Throwable th) {
                    OutputStream outputStream2 = mqaA00.A01;
                    if (outputStream2 == null) {
                        throw th;
                    }
                    outputStream2.close();
                    throw th;
                }
            } catch (Throwable th2) {
            }
        } catch (Throwable th3) {
            AbstractC44813L6s.A0D(c0m4).A03(bugReport, null, th3, 0, false);
            ((C48409N3p) c0m42.get()).A04(j, "persist_bug_report_failed", th3.toString());
            ((C48670NFy) c0m43.get()).A01(strValueOf, th3.getMessage(), false);
            File file = new File(path, "SerializedBugReport");
            NMI nmiA0D2 = AbstractC44813L6s.A0D(c0m4);
            C273418w.A0C(nmiA0D2.A00).markEventBuilder(30539800, "persist_fail_details").annotate("directory_exists", fileA0G.exists()).annotate("is_directory", fileA0G.isDirectory()).annotate("attachment_exists", file.exists()).annotate("bug_report_id", bugReport.A06).report();
            throw th3;
        }
    }

    public final void A06(File file) {
        if (file.exists() && file.isDirectory()) {
            C0PT.A02(file);
            if (C273418w.A0D(this.A06) == TriState.YES) {
                NMI nmi = (NMI) C273418w.A0D(this.A01);
                String path = file.getPath();
                C24750yX.A0C(path);
                AbstractC44814L6t.A1I(C273418w.A0C(nmi.A00).markEventBuilder(30539800, "delete_directory"), "directory", path);
            }
        }
    }
}
