package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.model.DeviceInfo;
import com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.model.UserAction;
import com.facebook.messaging.encryptedbackups.utils.lce.Lce;
import com.facebook.messaging.encryptedbackups.utils.lce.MaybeRetryableError;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.Bgj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24496Bgj extends C1H4 {
    public FbUserSession A00;
    public E6Y A01;
    public C26840CkQ A02;
    public C23200Ays A03;
    public MigColorScheme A04;

    /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        String strA09;
        int i;
        boolean z;
        E6Y e6y;
        Lce lce;
        C1GB c1gbA06;
        int i2;
        String strA0t;
        MaybeRetryableError maybeRetryableError;
        CharSequence charSequenceA00;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A04));
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        E6Y e6y2 = this.A01;
        if (e6y2 instanceof BVP) {
            i = 2132035121;
        } else {
            if (!(e6y2 instanceof BVQ)) {
                throw C18N.A16();
            }
            UserAction.User user = ((BVQ) e6y2).A00.A01;
            if (!(user instanceof UserAction.User.Self)) {
                if (!(user instanceof UserAction.User.Other)) {
                    throw C18N.A16();
                }
                C24750yX.A0K(user, "null cannot be cast to non-null type com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.model.UserAction.User.Other");
                strA09 = AbstractC480029j.A09(c2h4A0V, ((UserAction.User.Other) user).A00, 2132035131);
                if (!(e6y2 instanceof BVQ)) {
                    z = ((BVQ) e6y2).A02;
                }
                MigColorScheme migColorScheme = this.A04;
                c2h4A0V.A00(new C25126Bqt(null, migColorScheme, EnumC93924aW.A02, !z ? EnumC34121dP.A02 : EnumC34121dP.A06, C28261DSh.A00(this, 94), null, strA09, null, migColorScheme.B7S(), true, zA1b, true, true));
                e6y = this.A01;
                if (!(e6y instanceof BVQ)) {
                    lce = ((BVQ) e6y).A01;
                    if (lce instanceof Lce.Content) {
                        DeviceInfo deviceInfo = (DeviceInfo) ((Lce.Content) lce).A00;
                        String strA08 = deviceInfo.A01;
                        if (strA08 == null) {
                            strA08 = AbstractC480029j.A08(c2h4A0V, 2132035128);
                        }
                        C29X c29xA002 = C61672qw.A00(null, num, 1.0f, 1);
                        C41681s6 c41681s62 = c2h4A0V.A00;
                        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                        MigColorScheme migColorScheme2 = this.A04;
                        C29T c29t = C29T.A03;
                        C29V c29v = C29V.A0B;
                        long jA05 = AbstractC22356AkH.A05();
                        long jA052 = C18O.A05(EnumC45451zD.A07);
                        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
                        long jA053 = C18O.A05(enumC45451zD);
                        Integer num2 = C0RG.A06;
                        c2h4A0V2.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC165637oT.A0K(C61682qx.A00(null, num2, zA1b ? 1 : 0, jA053), AbstractC22353AkE.A0l(zA1b ? 1 : 0, jA05), zA1b ? 1 : 0, jA052), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme2, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
                        c2h4A0V2.A00(new C33P(null, AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(num2, zA1b ? 1 : 0, C18O.A05(enumC45451zD)), zA1b ? 1 : 0, AbstractC22359AkK.A06()), C29V.A09, migColorScheme2, deviceInfo.A00, C2IH.A07.textSizeSp, 4.0f, 1.25f));
                        c1gbA06 = C2H5.A06(c41681s62, c2h4A0V2, c29xA002);
                    } else {
                        if (!(lce instanceof Lce.Loading)) {
                            if (!(lce instanceof Lce.Error)) {
                                throw C18N.A16();
                            }
                            maybeRetryableError = (MaybeRetryableError) ((Lce.Error) lce).A00;
                            if (maybeRetryableError.A01) {
                                charSequenceA00 = maybeRetryableError.A00;
                            } else {
                                C0DK c0dkA0H = AbstractC165637oT.A0H(c2h4A0V.A00.A0C);
                                c0dkA0H.A03(maybeRetryableError.A00);
                                c0dkA0H.A05(new C23030Avj(C29688Dwh.A01(this, 39), this.A04.AwF(), zA1b ? 1 : 0), 33);
                                AbstractC22354AkF.A1A(c0dkA0H, c2h4A0V, 2132035129);
                                c0dkA0H.A01();
                                charSequenceA00 = c0dkA0H.A00();
                            }
                            C29X c29xA003 = C61672qw.A00(null, num, 1.0f, 1);
                            EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
                            long jA054 = C18O.A05(enumC45451zD2);
                            long jA06 = AbstractC22359AkK.A06();
                            Integer num3 = C0RG.A06;
                            C29X c29xA0L = AbstractC165637oT.A0L(c29xA003, AbstractC165607oQ.A0s(num3, zA1b ? 1 : 0, jA06), zA1b ? 1 : 0, jA054);
                            C41681s6 c41681s63 = c2h4A0V.A00;
                            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                            MigColorScheme migColorScheme3 = this.A04;
                            C29T c29t2 = C29T.A03;
                            c1gbA06 = AbstractC165607oQ.A0Z(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC165637oT.A0K(AbstractC22362AkN.A0c(null, enumC45451zD2, num3, zA1b ? 1 : 0), AbstractC22353AkE.A0l(zA1b ? 1 : 0, AbstractC22356AkH.A05()), zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A07)), null, EnumC49722Gy.A04, C29V.A0B, null, c29t2, migColorScheme3, null, charSequenceA00, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s63, c2h4A0V3, c29xA0L);
                        }
                        c1gbA06 = new C24936Bnp(null, EnumC45781zm.A02, this.A04, null);
                    }
                } else {
                    if (!(e6y instanceof BVP)) {
                        throw C18N.A16();
                    }
                    lce = ((BVP) e6y).A00;
                    if (lce instanceof Lce.Content) {
                        List<UserAction> list = (List) ((Lce.Content) lce).A00;
                        C27464CvY c27464CvYA0k = AbstractC22358AkJ.A0k();
                        C41681s6 c41681s64 = c2h4A0V.A00;
                        DBB dbbA00 = c27464CvYA0k.A00(c41681s64, this.A04);
                        for (UserAction userAction : list) {
                            UserAction.Action action = userAction.A00;
                            if (C24750yX.areEqual(action, UserAction.Action.TopLevelMessage.A00)) {
                                i2 = 2132035117;
                            } else if (C24750yX.areEqual(action, UserAction.Action.Reaction.A00)) {
                                i2 = 2132035118;
                            } else {
                                if (!(action instanceof UserAction.Action.Edit)) {
                                    throw C18N.A16();
                                }
                                i2 = 2132035117;
                            }
                            String strA082 = AbstractC480029j.A08(c2h4A0V, i2);
                            UserAction.User user2 = userAction.A01;
                            if (user2 instanceof UserAction.User.Self) {
                                strA0t = AbstractC480029j.A09(c2h4A0V, strA082, 2132035120);
                            } else {
                                if (!(user2 instanceof UserAction.User.Other)) {
                                    throw C18N.A16();
                                }
                                C24750yX.A0K(user2, "null cannot be cast to non-null type com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.model.UserAction.User.Other");
                                strA0t = AbstractC22356AkH.A0t(c2h4A0V, ((UserAction.User.Other) user2).A00, strA082, 2132035119);
                            }
                            C27858DAo c27858DAoA00 = C27858DAo.A00();
                            c27858DAoA00.A09(strA0t);
                            c27858DAoA00.A06(new DRR(userAction, this, 15));
                            C27858DAo.A01(dbbA00, c27858DAoA00);
                        }
                        ImmutableList immutableListA01 = C1C4.A01(dbbA00.A03);
                        C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s64);
                        c22957AuUA05.A2O(immutableListA01);
                        c22957AuUA05.A0Y(1.0f);
                        c22957AuUA05.A01.A04 = true;
                        C2SW c2sw = new C2SW();
                        c2sw.A01 = 1;
                        c2sw.A07 = new C2SY(new C44241wy(null, null, null, EnumC44251wz.A04, null, null, 2.0f, zA1b ? 1 : 0, zA1b ? 1 : 0, zA1b ? 1 : 0, zA1b, zA1b, zA1b, zA1b, true), null, null, zA1b, zA1b);
                        C51982Sb c51982SbACS = c2sw.ACS();
                        C22945AuI c22945AuI = c22957AuUA05.A01;
                        c22945AuI.A02 = c51982SbACS;
                        c22945AuI.A00 = this.A03;
                        c1gbA06 = C22957AuU.A06(c22957AuUA05);
                    } else {
                        if (!(lce instanceof Lce.Loading)) {
                            if (!(lce instanceof Lce.Error)) {
                                throw C18N.A16();
                            }
                            maybeRetryableError = (MaybeRetryableError) ((Lce.Error) lce).A00;
                            if (maybeRetryableError.A01) {
                            }
                            C29X c29xA0032 = C61672qw.A00(null, num, 1.0f, 1);
                            EnumC45451zD enumC45451zD22 = EnumC45451zD.A03;
                            long jA0542 = C18O.A05(enumC45451zD22);
                            long jA062 = AbstractC22359AkK.A06();
                            Integer num32 = C0RG.A06;
                            C29X c29xA0L2 = AbstractC165637oT.A0L(c29xA0032, AbstractC165607oQ.A0s(num32, zA1b ? 1 : 0, jA062), zA1b ? 1 : 0, jA0542);
                            C41681s6 c41681s632 = c2h4A0V.A00;
                            C2H4 c2h4A0V32 = AbstractC165627oS.A0V(c41681s632);
                            MigColorScheme migColorScheme32 = this.A04;
                            C29T c29t22 = C29T.A03;
                            c1gbA06 = AbstractC165607oQ.A0Z(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC165637oT.A0K(AbstractC22362AkN.A0c(null, enumC45451zD22, num32, zA1b ? 1 : 0), AbstractC22353AkE.A0l(zA1b ? 1 : 0, AbstractC22356AkH.A05()), zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A07)), null, EnumC49722Gy.A04, C29V.A0B, null, c29t22, migColorScheme32, null, charSequenceA00, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s632, c2h4A0V32, c29xA0L2);
                        }
                        c1gbA06 = new C24936Bnp(null, EnumC45781zm.A02, this.A04, null);
                    }
                }
                return AbstractC165607oQ.A0Y(c1gbA06, c41681s6, c2h4A0V, c29xA00);
            }
            i = 2132035133;
        }
        strA09 = AbstractC480029j.A08(c2h4A0V, i);
        if (!(e6y2 instanceof BVQ)) {
        }
        MigColorScheme migColorScheme4 = this.A04;
        c2h4A0V.A00(new C25126Bqt(null, migColorScheme4, EnumC93924aW.A02, !z ? EnumC34121dP.A02 : EnumC34121dP.A06, C28261DSh.A00(this, 94), null, strA09, null, migColorScheme4.B7S(), true, zA1b, true, true));
        e6y = this.A01;
        if (!(e6y instanceof BVQ)) {
        }
        return AbstractC165607oQ.A0Y(c1gbA06, c41681s6, c2h4A0V, c29xA00);
    }
}
