package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.LQk */
/* loaded from: classes9.dex */
public final class C45144LQk extends AbstractC48998Nek implements OWB, HMK {
    public final C0M4 A00;
    public final C0M4 A01 = C271818c.A00(65648);
    public final C0M4 A02;
    public final int A03;
    public final C0M4 A04;
    public final C0M4 A05;

    public C45144LQk() {
        C271818c c271818cA00 = C271818c.A00(101382);
        this.A04 = c271818cA00;
        this.A00 = C271918d.A00(131621);
        this.A05 = C271918d.A00(131721);
        this.A02 = C271918d.A00(114905);
        C273418w c273418wA0M = ECG.A0M();
        int i = 3;
        if (AbstractC93734aB.A11() == C02P.A0D) {
            if (!C18N.A1X(AbstractC44812L6r.A0e(c273418wA0M), 18311644606127001L)) {
                i = 10;
            }
        } else if (!((C34101G5h) c271818cA00.get()).A05) {
            i = 0;
        }
        this.A03 = i;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:84|141|85|(10:(6:87|139|88|134|89|(2:91|92)(16:93|(1:95)|144|96|105|138|106|136|107|142|108|(2:110|146)|145|111|119|(1:121)))|136|107|142|108|(0)|145|111|119|(0))|104|105|138|106) */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x00d8, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x00d9, code lost:
    
        p000X.C18960nH.A05(r3.getClass(), "File write failure", r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00c1 A[Catch: all -> 0x00cf, TRY_LEAVE, TryCatch #6 {all -> 0x00cf, blocks: (B:108:0x00b5, B:110:0x00c1), top: B:142:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00e8 A[Catch: all -> 0x0120, TRY_LEAVE, TryCatch #1 {, blocks: (B:82:0x001d, B:84:0x0024, B:85:0x0031, B:92:0x0063, B:96:0x007c, B:105:0x0097, B:106:0x009e, B:111:0x00cb, B:119:0x00e2, B:121:0x00e8, B:115:0x00d3, B:116:0x00d7, B:118:0x00d9, B:100:0x0084, B:101:0x0087, B:104:0x0092, B:103:0x0089), top: B:135:0x001d, inners: #3, #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00(int i) {
        List listSubList;
        ArrayList arrayListA0u;
        int iMin;
        DataOutputStream dataOutputStream;
        DataOutputStream dataOutputStream2;
        int i2;
        DataInputStream dataInputStream;
        DataInputStream dataInputStream2;
        AnonymousClass497 anonymousClass497 = (AnonymousClass497) this.A01.get();
        ViewerContext viewerContextAx1 = anonymousClass497.Ax1();
        if (viewerContextAx1 != ViewerContext.A01) {
            String str = viewerContextAx1.mUserId;
            C47649Mlu c47649Mlu = (C47649Mlu) this.A05.get();
            synchronized (c47649Mlu) {
                listSubList = null;
                if (!TextUtils.isEmpty(str)) {
                    File fileA0F = AnonymousClass001.A0F(c47649Mlu.A00.AZS(75213715), "logged_in_user_ids");
                    try {
                        dataInputStream = null;
                    } catch (IOException e) {
                        C18960nH.A05(c47649Mlu.getClass(), "File read failure", e);
                    }
                    try {
                        try {
                            if (fileA0F.exists()) {
                                try {
                                    dataInputStream2 = new DataInputStream(new BufferedInputStream(new FileInputStream(fileA0F)));
                                } catch (Throwable th) {
                                    th = th;
                                }
                                try {
                                    String utf = dataInputStream2.readUTF();
                                    if ("user_id_state".equals(utf)) {
                                        int i3 = dataInputStream2.readInt();
                                        arrayListA0u = AnonymousClass001.A0u(i3);
                                        for (int i4 = 0; i4 < i3; i4++) {
                                            arrayListA0u.add(dataInputStream2.readUTF());
                                        }
                                        AbstractC27591Ad.A00(dataInputStream2, false);
                                        arrayListA0u.remove(str);
                                        arrayListA0u.add(0, str);
                                        iMin = Math.min(arrayListA0u.size(), i);
                                        dataOutputStream = null;
                                        dataOutputStream2 = new DataOutputStream(new BufferedOutputStream(AbstractC44810L6p.A0b(fileA0F)));
                                        dataOutputStream2.writeUTF("user_id_state");
                                        dataOutputStream2.writeInt(iMin);
                                        for (i2 = 0; i2 < iMin; i2++) {
                                            dataOutputStream2.writeUTF(AbstractC44810L6p.A0t(arrayListA0u, i2));
                                        }
                                        AbstractC27591Ad.A00(dataOutputStream2, false);
                                        if (arrayListA0u.size() > i) {
                                            listSubList = arrayListA0u.subList(i, arrayListA0u.size());
                                        }
                                    } else {
                                        C18960nH.A0D(c47649Mlu.getClass(), "Invalid signature: %s", utf);
                                        AbstractC27591Ad.A00(dataInputStream2, true);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    dataInputStream = dataInputStream2;
                                    AbstractC27591Ad.A00(dataInputStream, true);
                                    throw th;
                                }
                            }
                            dataOutputStream2.writeUTF("user_id_state");
                            dataOutputStream2.writeInt(iMin);
                            while (i2 < iMin) {
                            }
                            AbstractC27591Ad.A00(dataOutputStream2, false);
                            if (arrayListA0u.size() > i) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            dataOutputStream = dataOutputStream2;
                            AbstractC27591Ad.A00(dataOutputStream, true);
                            throw th;
                        }
                        dataOutputStream2 = new DataOutputStream(new BufferedOutputStream(AbstractC44810L6p.A0b(fileA0F)));
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    arrayListA0u = AnonymousClass001.A0u(1);
                    arrayListA0u.remove(str);
                    arrayListA0u.add(0, str);
                    iMin = Math.min(arrayListA0u.size(), i);
                    dataOutputStream = null;
                }
            }
            if (listSubList != null) {
                int size = listSubList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    String strA0w = C18N.A0w(listSubList, i5);
                    C24750yX.A0G(strA0w, 0);
                    InterfaceC056402f interfaceC056402fA00 = C27831Be.A00((C27831Be) C273418w.A0D(((AnonymousClass194) anonymousClass497).A08), strA0w);
                    if (interfaceC056402fA00 != null) {
                        C06F c06fAQD = interfaceC056402fA00.AQD();
                        c06fAQD.A06();
                        c06fAQD.A0D();
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC50549OYa
    public void A83(AnonymousClass473 anonymousClass473) {
        C0M4 c0m4 = this.A01;
        if (((AnonymousClass497) c0m4.get()).BRa() && ((C34101G5h) this.A04.get()).A05) {
            AnonymousClass497 anonymousClass497 = (AnonymousClass497) c0m4.get();
            if (anonymousClass497.Awz() != null) {
                anonymousClass497.Ctk(anonymousClass497.Awz());
            }
        }
    }

    @Override // p000X.InterfaceC50549OYa
    public void AB9(AnonymousClass473 anonymousClass473) {
        A00(this.A03);
    }

    @Override // p000X.OWB
    public C4ZB AbL(FbUserSession fbUserSession) {
        return new C49521Npu(this);
    }

    @Override // p000X.InterfaceC50549OYa
    public String AvF() {
        return "LoggedInUserPersistentComponent";
    }

    @Override // p000X.OWB
    public long B0X() {
        return 86400000L;
    }

    @Override // p000X.HMK
    public void BuX() {
        A00(1);
    }
}
