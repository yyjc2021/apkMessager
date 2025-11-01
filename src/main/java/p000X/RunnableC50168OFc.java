package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.storage.cask.fbapps.FBCask;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.OFc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50168OFc implements Runnable {
    public static final String __redex_internal_original_name = "UIQRFileUploader$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C48265MyI A02;
    public final /* synthetic */ NDZ A03;
    public final /* synthetic */ C48114Mtz A04;

    public RunnableC50168OFc(Context context, FbUserSession fbUserSession, C48265MyI c48265MyI, NDZ ndz, C48114Mtz c48114Mtz) {
        this.A04 = c48114Mtz;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = ndz;
        this.A02 = c48265MyI;
    }

    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x036e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws IOException {
        String strA03;
        File fileA0F;
        File fileA00;
        String str;
        String str2;
        C44926LCt c44926LCt;
        C51316OqH c51316OqH;
        C46879MUd c46879MUd;
        String str3;
        StringBuilder sbA0k;
        String str4;
        MT2 mt2;
        C46447M1v c46447M1v;
        String str5;
        C48114Mtz c48114Mtz = this.A04;
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        NDZ ndz = this.A03;
        C48265MyI c48265MyI = this.A02;
        c48114Mtz.A00 = Integer.valueOf(c48114Mtz.A00.intValue() + 1);
        File fileA01 = ((FBCask) c48114Mtz.A01.get()).A01(fbUserSession, 985553099);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C48148Muh c48148Muh = ndz.A03;
        try {
            strA03 = ((C3MX) C273418w.A0D(c48148Muh.A02)).A03(((C3LT) C273418w.A0D(c48148Muh.A03)).A03);
        } catch (Exception unused) {
            strA03 = "";
        }
        C0M4 c0m4 = c48148Muh.A01.A00;
        c0m4.get();
        C0M4 c0m42 = c48148Muh.A04.A00;
        c0m42.get();
        String strA01 = C19510oB.A01();
        File file = null;
        String strA0e = C18O.A0e();
        int iA06 = (int) AnonymousClass001.A06();
        c0m4.get();
        c0m42.get();
        String str6 = (String) AbstractC272018e.A05(66266);
        c0m4.get();
        c0m4.get();
        c0m4.get();
        c0m4.get();
        c0m4.get();
        c0m4.get();
        c0m4.get();
        c0m42.get();
        c0m42.get();
        C273418w.A0G(c48148Muh.A00);
        C06D.A02(strA0e);
        C06D.A00(iA06);
        MVG mvg = new MVG();
        mvg.A03 = strA0e;
        mvg.A00 = iA06;
        mvg.A04 = strA01;
        mvg.A02 = "Android";
        mvg.A05 = str6;
        mvg.A01 = strA03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        List list = ndz.A04;
        if (list.isEmpty()) {
            str3 = "No tasks found to create files from.";
        } else {
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            int i = 1;
            MT2 mt22 = null;
            while (it.hasNext()) {
                try {
                    mt2 = (MT2) ((AsyncTask) it.next()).get();
                    arrayListA0t.add(mt2);
                    c46447M1v = mt2.A01;
                } catch (InterruptedException unused2) {
                } catch (ExecutionException unused3) {
                }
                if (c46447M1v == null) {
                    str5 = "root is null.";
                } else if (c46447M1v.A0g().isEmpty()) {
                    str5 = "root has no children.";
                } else {
                    Boolean bool = (Boolean) c46447M1v.A0d().A00(SX7.A0y);
                    if (bool == null || !bool.booleanValue()) {
                        try {
                            arrayListA0t2.add(c46447M1v);
                            i++;
                            mt22 = mt2;
                        } catch (InterruptedException unused4) {
                            mt22 = mt2;
                            sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Cannot get root from result ");
                            sbA0k.append(i);
                            sbA0k.append(" of ");
                            sbA0k.append(list.size());
                            str4 = " - interruption.";
                            NDZ.A01(ndz, AnonymousClass001.A0e(str4, sbA0k));
                            i++;
                        } catch (ExecutionException unused5) {
                            mt22 = mt2;
                            sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Cannot get root from result #");
                            sbA0k.append(i);
                            str4 = " - execution.";
                            NDZ.A01(ndz, AnonymousClass001.A0e(str4, sbA0k));
                            i++;
                        }
                    } else {
                        str5 = "root is probably android camera view.";
                    }
                }
                int size = list.size();
                StringBuilder sbA0n = AnonymousClass001.A0n("Skipped over root node from result ");
                sbA0n.append(i);
                sbA0n.append(" of ");
                sbA0n.append(size);
                sbA0n.append(" because ");
                String strA0e2 = AnonymousClass001.A0e(str5, sbA0n);
                C48325MzK c48325MzK = ndz.A00;
                C24750yX.A0G(strA0e2, 0);
                c48325MzK.A00.add(strA0e2);
                i++;
            }
            if (mt22 != null) {
                File fileA0F2 = null;
                try {
                    JSONObject jSONObjectCvh = ndz.A02.Cvh(mt22);
                    if (jSONObjectCvh == null) {
                        NDZ.A01(ndz, "Null serialized JSON node.");
                        fileA0F = null;
                    } else {
                        fileA0F = AnonymousClass001.A0F(fileA01, "redblock_hierarchy.json");
                        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(fileA0F));
                        ECJ.A1E(bufferedWriter, jSONObjectCvh);
                        bufferedWriter.close();
                    }
                } catch (IOException | Exception e) {
                    ndz.A00.A01.add(e);
                    fileA0F = null;
                }
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                Iterator it2 = arrayListA0t2.iterator();
                int i2 = 0;
                int iMax = Integer.MIN_VALUE;
                int iMax2 = Integer.MIN_VALUE;
                while (it2.hasNext()) {
                    NMM nmm = (NMM) it2.next();
                    i2++;
                    Object objA00 = nmm.A0d().A00(SX7.A1F);
                    if (objA00 != null) {
                        Rect rectA0n = nmm.A0n();
                        iMax = Math.max(iMax, rectA0n.right);
                        iMax2 = Math.max(iMax2, rectA0n.bottom);
                        arrayListA0t3.add(AbstractC36435HSq.A0e(objA00, rectA0n));
                    } else {
                        NDZ.A01(ndz, AbstractC10760Rg.A0q("Bitmap ", " of ", " was null.", i2, arrayListA0t2.size()));
                    }
                }
                if (iMax < 0 || iMax2 < 0) {
                    NDZ.A01(ndz, "Null screenshot bitmap.");
                    fileA00 = NDZ.A00(ndz, fileA01, arrayListA0t);
                    str = mvg.A01;
                    if (str != null) {
                        File fileA0F3 = AnonymousClass001.A0F(fileA01, "redblock_mobile_config.txt");
                        try {
                            FileWriter fileWriter = new FileWriter(fileA0F3);
                            try {
                                fileWriter.write(str);
                                file = fileA0F3;
                            } catch (IOException unused6) {
                            } finally {
                                fileWriter.close();
                            }
                        } catch (IOException unused7) {
                        }
                    }
                    if (fileA0F != null && fileA0F2 != null && fileA00 != null && (str2 = mvg.A04) != null) {
                        C44926LCt c44926LCt2 = new C44926LCt(fileA0F2, "image/jpeg");
                        C44926LCt c44926LCt3 = new C44926LCt(fileA0F, AbstractC50862Ofx.A00(25));
                        C44926LCt c44926LCt4 = new C44926LCt(fileA00, "text/plain");
                        c44926LCt = file == null ? new C44926LCt(file, "text/plain") : null;
                        C51313OqE c51313OqE = new C51313OqE();
                        c51313OqE.A03(EnumC44931LCz.A0R);
                        c51316OqH = new C51316OqH(c51313OqE);
                        Boolean boolValueOf = Boolean.valueOf(c44926LCt != null);
                        C48178MvO c48178MvO = new C48178MvO(context, fbUserSession, c48265MyI, mvg, c48114Mtz, strA0e, str2);
                        c46879MUd = new C46879MUd();
                        AtomicInteger atomicInteger = new AtomicInteger(boolValueOf.booleanValue() ? 4 : 3);
                        C49340NmQ c49340NmQ = new C49340NmQ();
                        c49340NmQ.A02 = atomicInteger;
                        c49340NmQ.A00 = c46879MUd;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c46879MUd.A00 = c49340NmQ;
                        C49340NmQ c49340NmQ2 = new C49340NmQ();
                        c49340NmQ2.A02 = atomicInteger;
                        c49340NmQ2.A00 = c46879MUd;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c46879MUd.A03 = c49340NmQ2;
                        C49340NmQ c49340NmQ3 = new C49340NmQ();
                        c49340NmQ3.A02 = atomicInteger;
                        c49340NmQ3.A00 = c46879MUd;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c46879MUd.A01 = c49340NmQ3;
                        C49340NmQ c49340NmQ4 = new C49340NmQ();
                        c49340NmQ4.A02 = atomicInteger;
                        c49340NmQ4.A00 = c46879MUd;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c46879MUd.A02 = c49340NmQ4;
                        c46879MUd.A04 = c48178MvO;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        try {
                            C0M4 c0m43 = c48114Mtz.A03;
                            ((C104034tl) c0m43.get()).A00.DBu(c51316OqH, c44926LCt2, c46879MUd.A03);
                            ((C104034tl) c0m43.get()).A00.DBu(c51316OqH, c44926LCt3, c46879MUd.A00);
                            ((C104034tl) c0m43.get()).A00.DBu(c51316OqH, c44926LCt4, c46879MUd.A01);
                            if (c44926LCt == null) {
                                ((C104034tl) c0m43.get()).A00.DBu(c51316OqH, c44926LCt, c46879MUd.A02);
                                return;
                            }
                            return;
                        } catch (C52312PkR unused8) {
                            c48265MyI.A00(new C47986Mrb());
                            return;
                        }
                    }
                } else {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
                    Iterator it3 = arrayListA0t3.iterator();
                    while (it3.hasNext()) {
                        Pair pair = (Pair) it3.next();
                        Bitmap bitmap = (Bitmap) pair.first;
                        Rect rect = (Rect) pair.second;
                        int i3 = rect.left;
                        int i4 = rect.top;
                        if (bitmapCreateBitmap == null) {
                            bitmapCreateBitmap = bitmap;
                        } else {
                            new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, i3, i4, new Paint(2));
                        }
                    }
                    if (bitmapCreateBitmap != null) {
                        fileA0F2 = AnonymousClass001.A0F(fileA01, "redblock_screenshot.png");
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileA0F2);
                            fileOutputStreamA0b.write(byteArray);
                            fileOutputStreamA0b.flush();
                            fileOutputStreamA0b.close();
                        } catch (IOException e2) {
                            ndz.A00.A01.add(e2);
                            fileA0F2 = null;
                        }
                    }
                    fileA00 = NDZ.A00(ndz, fileA01, arrayListA0t);
                    str = mvg.A01;
                    if (str != null) {
                    }
                    if (fileA0F != null) {
                        C44926LCt c44926LCt22 = new C44926LCt(fileA0F2, "image/jpeg");
                        C44926LCt c44926LCt32 = new C44926LCt(fileA0F, AbstractC50862Ofx.A00(25));
                        C44926LCt c44926LCt42 = new C44926LCt(fileA00, "text/plain");
                        if (file == null) {
                        }
                        C51313OqE c51313OqE2 = new C51313OqE();
                        c51313OqE2.A03(EnumC44931LCz.A0R);
                        c51316OqH = new C51316OqH(c51313OqE2);
                        Boolean boolValueOf2 = Boolean.valueOf(c44926LCt != null);
                        C48178MvO c48178MvO2 = new C48178MvO(context, fbUserSession, c48265MyI, mvg, c48114Mtz, strA0e, str2);
                        c46879MUd = new C46879MUd();
                        AtomicInteger atomicInteger2 = new AtomicInteger(boolValueOf2.booleanValue() ? 4 : 3);
                        C49340NmQ c49340NmQ5 = new C49340NmQ();
                        c49340NmQ5.A02 = atomicInteger2;
                        c49340NmQ5.A00 = c46879MUd;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c46879MUd.A00 = c49340NmQ5;
                        C49340NmQ c49340NmQ22 = new C49340NmQ();
                        c49340NmQ22.A02 = atomicInteger2;
                        c49340NmQ22.A00 = c46879MUd;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c46879MUd.A03 = c49340NmQ22;
                        C49340NmQ c49340NmQ32 = new C49340NmQ();
                        c49340NmQ32.A02 = atomicInteger2;
                        c49340NmQ32.A00 = c46879MUd;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c46879MUd.A01 = c49340NmQ32;
                        C49340NmQ c49340NmQ42 = new C49340NmQ();
                        c49340NmQ42.A02 = atomicInteger2;
                        c49340NmQ42.A00 = c46879MUd;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c46879MUd.A02 = c49340NmQ42;
                        c46879MUd.A04 = c48178MvO2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C0M4 c0m432 = c48114Mtz.A03;
                        ((C104034tl) c0m432.get()).A00.DBu(c51316OqH, c44926LCt22, c46879MUd.A03);
                        ((C104034tl) c0m432.get()).A00.DBu(c51316OqH, c44926LCt32, c46879MUd.A00);
                        ((C104034tl) c0m432.get()).A00.DBu(c51316OqH, c44926LCt42, c46879MUd.A01);
                        if (c44926LCt == null) {
                        }
                    }
                }
                c48265MyI.A00(new C47986Mrb());
            }
            str3 = "No valid windows to upload.";
        }
        NDZ.A01(ndz, str3);
        NDZ.A00(ndz, fileA01, arrayListA0t);
        c48265MyI.A00(new C47986Mrb());
    }
}
