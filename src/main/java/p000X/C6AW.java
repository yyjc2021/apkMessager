package p000X;

import android.net.Uri;
import java.lang.reflect.InvocationTargetException;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: X.6AW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6AW implements C68G {
    public static final C6AW A01 = new C6AW();
    public static final C273418w A00 = C273518x.A00(284);
    public static final InterfaceC21907AcR A02 = C6AX.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a0  */
    @Override // p000X.C68G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        Object objBPU;
        AbstractC187648sH abstractC187648sHA02;
        AbstractC187648sH abstractC187648sH;
        String strA0X;
        C36550HYd c36550HYd;
        C188558ug c188558ug;
        String strA0A;
        EnumC188568uh enumC188568uhA0D;
        C22571Anq c22571Anq = null;
        if (c6dj == 0 || ((ECS) c6dj).mResultSet.getCount() == 0 || c6dj.AZp(0) != 7 || (objBPU = c6dj.BPU()) == null || (abstractC187648sHA02 = ((AbstractC187648sH) objBPU).A02(C139216fW.class, "layout_extension")) == null || AbstractC93754aD.A01(abstractC187648sHA02) != 1481074336) {
            return null;
        }
        JSONObject jSONObject = abstractC187648sHA02.A00;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
        if (jSONObjectOptJSONObject != null) {
            try {
                abstractC187648sH = (AbstractC187648sH) C153717Gk.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                AbstractC187648sH.A02 = e;
            }
            if (abstractC187648sH != null) {
                JSONObject jSONObject2 = abstractC187648sH.A00;
                Uri uriA04 = null;
                String strA19 = AbstractC93734aB.A19("title", jSONObject2);
                Iy5 iy5 = (Iy5) AbstractC93754aD.A0j(Iy5.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "alignment", jSONObject2);
                if (iy5 != null) {
                    String strA0c = AbstractC93764aE.A0c("subtitle", jSONObject2);
                    JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("attribution_icon");
                    if (jSONObjectOptJSONObject2 != null) {
                        try {
                            AbstractC187648sH abstractC187648sH2 = (AbstractC187648sH) C153737Gm.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject2);
                            if (abstractC187648sH2 != null && (strA0X = AbstractC93764aE.A0X(new C7A7(abstractC187648sH2.A00), C273418w.A0D(A00))) != null) {
                                uriA04 = C0C4.A04(strA0X);
                            }
                        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
                            AbstractC187648sH.A02 = e2;
                        }
                    }
                    c36550HYd = new C36550HYd(uriA04, iy5, strA19, strA0c);
                } else {
                    c36550HYd = null;
                }
            }
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("footer");
        if (jSONObjectOptJSONObject3 != null) {
            try {
                AbstractC187648sH abstractC187648sH3 = (AbstractC187648sH) C153707Gj.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject3);
                if (abstractC187648sH3 != null) {
                    JSONObject jSONObjectOptJSONObject4 = abstractC187648sH3.A00.optJSONObject("cta");
                    if (jSONObjectOptJSONObject4 != null) {
                        try {
                            AbstractC187648sH abstractC187648sH4 = (AbstractC187648sH) C153727Gl.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject4);
                            if (abstractC187648sH4 != null && (strA0A = (c188558ug = new C188558ug(abstractC187648sH4.A00)).A0A("title")) != null && (enumC188568uhA0D = c188558ug.A0D()) != null) {
                                String strA0A2 = c188558ug.A0A("target_id");
                                EnumC125845w6 enumC125845w6A00 = C6DK.A00(c188558ug);
                                String strA0A3 = c188558ug.A0A("action_url");
                                String strA0A4 = c188558ug.A0A("native_url");
                                c22571Anq = new C22571Anq(new C186418px(new C130906Du((strA0A3 == null || strA0A3.length() == 0) ? null : C0C4.A04(strA0A3), (strA0A4 == null || strA0A4.length() == 0) ? null : C0C4.A04(strA0A4), enumC125845w6A00, null, strA0A2 != null ? C18O.A0c(strA0A2) : null, AbstractC93754aD.A0u(Locale.ROOT, C24750yX.A03(enumC188568uhA0D))), strA0A), 26);
                            }
                        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e3) {
                            AbstractC187648sH.A02 = e3;
                        }
                    }
                }
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e4) {
                AbstractC187648sH.A02 = e4;
            }
        }
        return new C9IL(1, c36550HYd, c22571Anq);
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
