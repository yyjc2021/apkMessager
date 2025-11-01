package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.stickers.model.StickerCapabilities;
import com.facebook.threadtheme.mca.MailboxThreadThemeJNI;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Set;

/* renamed from: X.8uV */
/* loaded from: classes5.dex */
public final class C188448uV implements MailboxCallback {

    /* renamed from: $t */
    public final int f563$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C188448uV(int i, Object obj, Object obj2, Object obj3) {
        this.f563$t = i;
        this.A02 = obj2;
        this.A00 = obj;
        this.A01 = obj3;
    }

    public static String A00(C0M4 c0m4, ECS ecs, int i) {
        return ((C0C9) c0m4.get()).A04(ecs.mResultSet.getNullableLong(i, 4), ecs.mResultSet.getString(i, 2), ecs.mResultSet.getString(i, 3), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0218  */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        Object objA0t;
        C143476nB c143476nB;
        Uri uriA0H;
        switch (this.f563$t) {
            case 0:
                ECS ecs = (ECS) ((MailboxNullable) obj).value;
                if (ecs != null && C18N.A04(ecs) > 0) {
                    C1721481w c1721481w = (C1721481w) this.A02;
                    Set set = (Set) ((C139866gc) C273418w.A0D(c1721481w.A05)).A00.get(c1721481w.A06);
                    if (set == null || !set.contains(Long.valueOf(((C139876gd) this.A01).A00))) {
                        C1721481w.A02(c1721481w, (AbstractC187088rA) this.A00, true);
                        break;
                    }
                }
                break;
            case 1:
                C168637uY c168637uY = (C168637uY) obj;
                C142886mD.A02((FbUserSession) this.A00, (C142886mD) this.A02, (C168537uO) this.A01, c168637uY.A00, C18O.A1Y(c168637uY.A01, true) ? AbstractC47202MeB.A00(C0RG.A00) : null);
                break;
            case 2:
                MailboxThreadThemeJNI.dispatchVOO(1, obj, ((AbstractC89134Dp) this.A02).A00);
                ((MailboxObservableImpl) this.A01).setResult(null);
                break;
            default:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                C206609r0 c206609r0 = (C206609r0) this.A00;
                C21061A0p c21061A0p = (C21061A0p) this.A02;
                ECS ecs2 = (ECS) mailboxNullable.value;
                if (ecs2 == null || C18N.A04(ecs2) <= 0) {
                    objA0t = C17700kr.A00;
                } else {
                    StickerCapabilities stickerCapabilitiesA00 = AbstractC1718680i.A00();
                    objA0t = AnonymousClass001.A0t();
                    int iA04 = C18N.A04(ecs2);
                    for (int i = 0; i < iA04; i++) {
                        String strValueOf = String.valueOf(ecs2.mResultSet.getNullableLong(i, 17));
                        String string = ecs2.mResultSet.getString(i, 1);
                        boolean zAreEqual = C24750yX.areEqual(strValueOf, "1107390527603029");
                        boolean zAreEqual2 = C24750yX.areEqual(strValueOf, StrictModeDI.empty);
                        if ((zAreEqual || zAreEqual2) && string != null) {
                            String string2 = ecs2.mResultSet.getString(i, 5);
                            if (string2 != null && AbstractC18130li.A0V(string2, "tam", false)) {
                                String strA0w = C18N.A0w(C18O.A0w(string2, "//", 0), 1);
                                long j = Long.parseLong(C18N.A0w(C18O.A0w(strA0w, "?", 0), 0));
                                String str = (String) C18O.A0w(strA0w, "content_token=", 0).get(1);
                                Uri uriA04 = null;
                                try {
                                    uriA04 = C0C4.A04(string2);
                                } catch (SecurityException | UnsupportedOperationException unused) {
                                }
                                string = ((C123075qq) C273418w.A0D(c21061A0p.A02)).A01(C24750yX.areEqual(uriA04 != null ? uriA04.getQueryParameter("is_preview") : null, ConstantsKt.CAMERA_ID_BACK) ? C0RG.A01 : C0RG.A0C, str, null, j).toString();
                            }
                            C0M4 c0m4 = c21061A0p.A00.A00;
                            String strA04 = ((C0C9) c0m4.get()).A04(ecs2.mResultSet.getNullableLong(i, 7), AbstractC93734aB.A16(ecs2, i, 5), ecs2.mResultSet.getString(i, 6), false);
                            String strA00 = A00(c0m4, ecs2, i);
                            if (string == null || string.length() == 0) {
                                if (strA04 == null || strA04.length() == 0) {
                                    string = "";
                                    if (strA00 == null || strA00.length() == 0) {
                                        C273418w.A0G(c21061A0p.A01);
                                        if (C210179zS.A00()) {
                                            string = null;
                                        }
                                    } else if (strA04 == null) {
                                        C273418w.A0G(c21061A0p.A01);
                                        if (C210179zS.A00()) {
                                            string = strA00;
                                        }
                                    }
                                } else {
                                    string = strA04;
                                }
                            }
                            Uri uriA00 = C21061A0p.A00(c21061A0p, string);
                            c143476nB = new C143476nB();
                            c143476nB.A08 = uriA00;
                            c143476nB.A07 = uriA00;
                            c143476nB.A03(stickerCapabilitiesA00);
                            c143476nB.A0F = zAreEqual ? "1107390527603029" : "930215145186465";
                            c143476nB.A0D = string;
                            C273418w.A0G(c21061A0p.A01);
                            c143476nB.A01 = C210179zS.A00() ? null : Uri.EMPTY;
                            c143476nB.A0A = EnumC143496nE.CUSTOM;
                        } else {
                            C0M4 c0m42 = c21061A0p.A00.A00;
                            Uri uriA002 = C21061A0p.A00(c21061A0p, ((C0C9) c0m42.get()).A04(ecs2.mResultSet.getNullableLong(i, 15), ecs2.mResultSet.getString(i, 13), ecs2.mResultSet.getString(i, 14), false));
                            String strA042 = ((C0C9) c0m42.get()).A04(ecs2.mResultSet.getNullableLong(i, 7), ecs2.mResultSet.getString(i, 5), ecs2.mResultSet.getString(i, 6), false);
                            String strA002 = A00(c0m42, ecs2, i);
                            c143476nB = new C143476nB();
                            if (strA042 != null && strA042.length() != 0) {
                                uriA0H = AbstractC93734aB.A0H(strA042);
                            } else if (strA002 == null || strA002.length() == 0) {
                                C273418w.A0G(c21061A0p.A01);
                                uriA0H = C210179zS.A00() ? null : Uri.EMPTY;
                            } else {
                                uriA0H = AbstractC93734aB.A0H(strA002);
                            }
                            c143476nB.A08 = uriA0H;
                            c143476nB.A03(stickerCapabilitiesA00);
                            String strValueOf2 = String.valueOf(ecs2.mResultSet.getNullableLong(i, 17));
                            C24750yX.A0G(strValueOf2, 0);
                            c143476nB.A0F = strValueOf2;
                            String strValueOf3 = String.valueOf(ecs2.mResultSet.getLong(i, 0));
                            C24750yX.A0G(strValueOf3, 0);
                            c143476nB.A0D = strValueOf3;
                            c143476nB.A0E = ecs2.mResultSet.getString(i, 19);
                            c143476nB.A04 = uriA002;
                            c143476nB.A01 = C21061A0p.A00(c21061A0p, ((C0C9) c0m42.get()).A04(ecs2.mResultSet.getNullableLong(i, 11), ecs2.mResultSet.getString(i, 9), ecs2.mResultSet.getString(i, 10), false));
                        }
                        objA0t.add(c143476nB.A00());
                    }
                }
                c206609r0.A00.set(objA0t);
                break;
        }
    }
}
