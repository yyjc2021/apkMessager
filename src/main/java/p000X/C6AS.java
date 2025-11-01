package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.6AS, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6AS implements InterfaceC163187k2 {
    public Context A00;
    public FbUserSession A01;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00db, code lost:
    
        if (r4 != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00de, code lost:
    
        if (r4 != false) goto L21;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC163187k2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC21909AcT A4m(InterfaceC165277nf interfaceC165277nf) {
        boolean z;
        JSONObject jSONObjectOptJSONObject;
        int i;
        C186418px[] c186418pxArr;
        String str;
        Uri uri;
        EnumC125845w6 enumC125845w6;
        Integer num;
        Long l;
        Context context;
        int i2;
        List listA1H;
        JSONObject jSONObject = null;
        C24750yX.A0G(interfaceC165277nf, 0);
        AbstractC187648sH abstractC187648sH = (AbstractC187648sH) interfaceC165277nf;
        if (AbstractC93754aD.A01(abstractC187648sH) != -1944262033) {
            z = false;
        } else {
            jSONObject = abstractC187648sH.A00;
            z = true;
        }
        if (z && (jSONObjectOptJSONObject = jSONObject.optJSONObject("transaction_data")) != null) {
            try {
                AbstractC187648sH abstractC187648sH2 = (AbstractC187648sH) C7GX.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
                if (abstractC187648sH2 != null) {
                    JSONObject jSONObject2 = abstractC187648sH2.A00;
                    int iOptInt = jSONObject2.optInt("status");
                    for (Integer num2 : C0RG.A00(12)) {
                        switch (num2.intValue()) {
                            case 1:
                                i = 1;
                                break;
                            case 2:
                                i = 2;
                                break;
                            case 3:
                                i = 3;
                                break;
                            case 4:
                                i = 4;
                                break;
                            case 5:
                                i = 5;
                                break;
                            case 6:
                                i = 6;
                                break;
                            case 7:
                                i = 7;
                                break;
                            case 8:
                                i = 8;
                                break;
                            case 9:
                                i = 9;
                                break;
                            case 10:
                                i = 10;
                                break;
                            case 11:
                                i = 11;
                                break;
                            default:
                                i = 0;
                                break;
                        }
                        if (i == iOptInt) {
                            int iOptInt2 = jSONObject2.optInt("amount");
                            String strA19 = AbstractC93734aB.A19("currency_symbol", jSONObject2);
                            EnumC198299Yk enumC198299Yk = (EnumC198299Yk) AbstractC93754aD.A0j(EnumC198299Yk.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "transaction_type", jSONObject2);
                            EnumC56806SWo enumC56806SWo = EnumC56806SWo.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                            EnumC56806SWo enumC56806SWo2 = (EnumC56806SWo) AbstractC93754aD.A0j(enumC56806SWo, "initiating_user_wallet_type", jSONObject2);
                            EnumC56806SWo enumC56806SWo3 = (EnumC56806SWo) AbstractC93764aE.A0U(enumC56806SWo, "target_user_wallet_type", jSONObject2);
                            boolean zAreEqual = C24750yX.areEqual(String.valueOf(jSONObject2.optLong("initiating_user_fb_id")), ((FbUserSessionImpl) this.A01).A00);
                            long jOptLong = jSONObject2.optLong(ECE.A00(151));
                            boolean zA1W = C18O.A1W(enumC198299Yk, EnumC198299Yk.PAYMENT);
                            switch (num2.intValue()) {
                                case 0:
                                case 1:
                                    if (!zAreEqual) {
                                        if (zA1W) {
                                            c186418pxArr = new C186418px[2];
                                            str = "xma_p2p_opg_transfer";
                                            uri = null;
                                            enumC125845w6 = null;
                                            num = null;
                                            l = null;
                                            c186418pxArr[0] = new C186418px(new C130906Du(null, null, null, null, null, "xma_p2p_opg_transfer"), C18N.A0t(this.A00, 2132029963));
                                            context = this.A00;
                                            i2 = 2132029962;
                                        } else {
                                            c186418pxArr = new C186418px[2];
                                            str = "xma_p2p_opg_transfer";
                                            uri = null;
                                            enumC125845w6 = null;
                                            num = null;
                                            l = null;
                                            c186418pxArr[0] = new C186418px(new C130906Du(null, null, null, null, null, "xma_p2p_opg_transfer"), C18N.A0t(this.A00, 2132029963));
                                            context = this.A00;
                                            i2 = 2132029964;
                                        }
                                        c186418pxArr[1] = new C186418px(new C130906Du(null, uri, enumC125845w6, num, l, str), C18N.A0t(context, i2));
                                        listA1H = AbstractC16250gj.A1H(c186418pxArr);
                                        break;
                                    }
                                    listA1H = C17700kr.A00;
                                    break;
                                case 2:
                                    break;
                                case 3:
                                    break;
                                default:
                                    listA1H = C17700kr.A00;
                                    break;
                            }
                            C18O.A1P(enumC56806SWo2, 1, enumC198299Yk);
                            C166127pQ c166127pQ = new C166127pQ();
                            c166127pQ.A02 = enumC56806SWo2;
                            c166127pQ.A03 = enumC56806SWo3;
                            c166127pQ.A00 = iOptInt2;
                            c166127pQ.A06 = strA19;
                            c166127pQ.A05 = num2;
                            c166127pQ.A01 = jOptLong;
                            c166127pQ.A04 = enumC198299Yk;
                            c166127pQ.A08 = zAreEqual;
                            c166127pQ.A07 = listA1H;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c166127pQ;
                        }
                    }
                    throw AbstractC10760Rg.A03("Invalid transaction status value: ", iOptInt);
                }
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                AbstractC187648sH.A02 = e;
                return null;
            }
        }
        return null;
    }
}
