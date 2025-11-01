package p000X;

import android.content.Context;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.compose.p002ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.tigon.tigonhuc.HucClient;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;

/* renamed from: X.SoB, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57478SoB {
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f5  */
    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, U6Z u6z, C53512a1 c53512a1, C53612aB c53612aB, String str, float f, int i, int i2, long j) {
        Path pathA0W;
        C53612aB c53612aB2 = c53612aB;
        long j2 = j;
        U6Z u6z2 = u6z;
        float f2 = f;
        UCC ucc2 = ucc;
        C18O.A1K(c53512a1, 0, str);
        interfaceC10960Sg.DCg(215927524);
        int iA07 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, c53512a1) | i : i;
        if ((i2 & 2) != 0) {
            iA07 |= 48;
        } else if ((i & 48) == 0) {
            iA07 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, str);
        }
        int i3 = i2 & 4;
        if (i3 != 0) {
            iA07 |= 384;
        } else if ((i & 384) == 0) {
            iA07 |= AbstractC56226RyZ.A0D(interfaceC10960Sg, ucc2);
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            iA07 |= 3072;
        } else if ((i & 3072) == 0) {
            iA07 |= AbstractC56225RyY.A05(interfaceC10960Sg.AEd(f2) ? 1 : 0);
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            iA07 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA07 |= AbstractC56226RyZ.A0F(interfaceC10960Sg, u6z2);
        }
        int i6 = i2 & 32;
        int iA08 = 196608;
        if (i6 != 0) {
            iA07 |= iA08;
        } else if ((i & 196608) == 0) {
            iA08 = AbstractC56225RyY.A08(interfaceC10960Sg.AEf(j2) ? 1 : 0);
            iA07 |= iA08;
        }
        int i7 = i2 & 64;
        int iA06 = 1572864;
        if (i7 != 0) {
            iA07 |= iA06;
        } else if ((i & 1572864) == 0) {
            iA06 = AbstractC56225RyY.A06(interfaceC10960Sg.AEi(c53612aB2) ? 1 : 0);
            iA07 |= iA06;
        }
        if ((599187 & iA07) == 599186 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (i4 != 0) {
                f2 = 50.0f;
            }
            if (i5 != 0) {
                u6z2 = C58937TfL.A00;
            }
            if (i6 != 0) {
                j2 = TVs.A04;
            }
            if (i7 != 0) {
                c53612aB2 = C53612aB.A0C;
            }
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Context context = (Context) TUZ.A04(c11000Sk, AndroidCompositionLocals_androidKt.A01);
            InterfaceC60178UCi interfaceC60178UCi = (InterfaceC60178UCi) TUZ.A04(c11000Sk, TRj.A00);
            boolean zA1P = AnonymousClass001.A1P(iA07 & 7168, EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) | AbstractC56225RyY.A1R(interfaceC10960Sg, context, interfaceC60178UCi) | interfaceC10960Sg.AEg(c53512a1) | AnonymousClass001.A1P(57344 & iA07, Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) | ((458752 & iA07) == 131072) | interfaceC10960Sg.AEg(c53612aB2);
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (!zA1P) {
                Object obj = objA0G;
                if (objA0G == C10950Sf.A00) {
                    int iCsv = interfaceC60178UCi.Csv(f2);
                    if (C24750yX.areEqual(u6z2, C58937TfL.A00)) {
                        float f3 = iCsv;
                        pathA0W = AbstractC36435HSq.A0W();
                        pathA0W.addOval(new RectF(0.0f, 0.0f, f3, f3), Path.Direction.CW);
                        pathA0W.close();
                    } else if (!(u6z2 instanceof C58936TfK) || (pathA0W = ((C58936TfK) u6z2).A00) == null) {
                        pathA0W = null;
                    }
                    C40983JaD c40983JaDA1S = ((HTL) AbstractC272018e.A05(402)).A1S(context, pathA0W, null, CallerContext.A0B("FrescoUserTile"), null, c53512a1, c53612aB2, null, 0.0f, iCsv, TSS.A01(j2), 0, false);
                    c40983JaDA1S.A03();
                    Drawable drawable = c40983JaDA1S.A08;
                    if (drawable != null) {
                        drawable.setBounds(0, 0, iCsv, iCsv);
                    }
                    Drawable drawable2 = c40983JaDA1S.A07;
                    if (drawable2 != null) {
                        drawable2.setBounds(0, 0, iCsv, iCsv);
                    }
                    C11000Sk.A0n(c11000Sk, c40983JaDA1S);
                    obj = c40983JaDA1S;
                }
                C40983JaD c40983JaD = (C40983JaD) obj;
                boolean zAEi = interfaceC10960Sg.AEi(c40983JaD);
                Object objA0G2 = C11000Sk.A0G(c11000Sk);
                if (zAEi || objA0G2 == C10950Sf.A00) {
                    objA0G2 = new C22399Akz(c40983JaD, 9);
                    C11000Sk.A0n(c11000Sk, objA0G2);
                }
                TUE.A01(interfaceC10960Sg, c40983JaD, (Function1) objA0G2);
                Drawable drawable3 = c40983JaD.A08;
                if (drawable3 == null) {
                    throw AnonymousClass001.A0O();
                }
                AbstractC57353Slt.A00(interfaceC10960Sg, null, ucc2, null, TK9.A00(drawable3, interfaceC10960Sg), null, str, 0.0f, (iA07 & 112) | (iA07 & 896), HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
            }
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C60007U3t(ucc2, u6z2, c53512a1, c53612aB2, str, f2, i, i2, j2));
        }
    }
}
