package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import redex.C$StoreFenceHelper;

/* renamed from: X.Rhm */
/* loaded from: classes10.dex */
public abstract class AbstractC55432Rhm extends AbstractC55458RiC implements InterfaceC56219RyN {
    public final String A00;
    public final C5I4 A01;
    public final C5I6 A02;
    public final JsonElement A03;

    public AbstractC55432Rhm(String str, C5I4 c5i4, JsonElement jsonElement) {
        this.A01 = c5i4;
        this.A03 = jsonElement;
        this.A00 = str;
        this.A02 = c5i4.A00;
    }

    public static final C55463RiJ A05(Number number, String str, String str2) {
        StringBuilder sbA18 = AbstractC50864Ofz.A18(str2, 2);
        sbA18.append(AbstractC93724aA.A00(886));
        sbA18.append(number);
        sbA18.append(" with key ");
        sbA18.append(str);
        sbA18.append(AbstractC93724aA.A00(550));
        String strA0b = AnonymousClass001.A0b(AbstractC53957Qjq.A00(-1, str2), sbA18);
        C24750yX.A0G(strA0b, 1);
        return new C55463RiJ(strA0b);
    }

    public static final void A06(String str, String str2, JsonPrimitive jsonPrimitive, AbstractC55432Rhm abstractC55432Rhm) {
        boolean zA0W = C24750yX.A0W("i", 1, str);
        String strA0n = C18P.A0n(zA0W ? "an " : "a ", str, AnonymousClass001.A0k());
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Failed to parse literal '");
        sbA0k.append(jsonPrimitive);
        sbA0k.append("' as ");
        sbA0k.append(strA0n);
        sbA0k.append(" value at element: ");
        throw AbstractC53957Qjq.A01(abstractC55432Rhm.A0K().toString(), AnonymousClass001.A0e(AbstractC10760Rg.A0b(abstractC55432Rhm.A0H(), str2, '.'), sbA0k), -1);
    }

    public JsonElement A0J() {
        if (this instanceof C55460RiG) {
            return ((C55460RiG) this).A02;
        }
        if (!(this instanceof C55462RiI)) {
            return ((C55459RiF) this).A00;
        }
        C55462RiI c55462RiI = (C55462RiI) this;
        return c55462RiI instanceof C55461RiH ? ((C55461RiH) c55462RiI).A03 : c55462RiI.A02;
    }

    public final JsonElement A0K() {
        JsonElement jsonElementA0L;
        String str = (String) AbstractC12100Xa.A0X(super.A01);
        return (str == null || (jsonElementA0L = A0L(str)) == null) ? A0J() : jsonElementA0L;
    }

    public JsonElement A0L(String str) {
        JsonObject jsonObject;
        Object objA0H;
        if (this instanceof C55460RiG) {
            JsonArray jsonArray = ((C55460RiG) this).A02;
            objA0H = jsonArray.A00.get(Integer.parseInt(str));
        } else {
            if (!(this instanceof C55462RiI)) {
                C55459RiF c55459RiF = (C55459RiF) this;
                if (str == "primitive") {
                    return c55459RiF.A00;
                }
                throw AnonymousClass001.A0L("This input can only handle primitives with 'primitive' tag");
            }
            C55462RiI c55462RiI = (C55462RiI) this;
            if (c55462RiI instanceof C55461RiH) {
                C55461RiH c55461RiH = (C55461RiH) c55462RiI;
                if (c55461RiH.A00 % 2 == 0) {
                    SerialDescriptor serialDescriptor = AbstractC51127Okb.A00;
                    objA0H = new JsonLiteral(str, true);
                } else {
                    jsonObject = c55461RiH.A03;
                }
            } else {
                jsonObject = c55462RiI.A02;
            }
            C24750yX.A0G(jsonObject, 0);
            objA0H = C0NO.A0H(str, jsonObject);
        }
        return (JsonElement) objA0H;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.encoding.Decoder
    public InterfaceC56098Rvo ABN(SerialDescriptor serialDescriptor) {
        String strBD6;
        StringBuilder sbA0n;
        Class cls;
        C55460RiG c55460RiG;
        C24750yX.A0G(serialDescriptor, 0);
        JsonElement jsonElementA0K = A0K();
        AbstractC52807Ptj abstractC52807PtjAvE = serialDescriptor.AvE();
        if (!C24750yX.areEqual(abstractC52807PtjAvE, C5IN.A00) && !(abstractC52807PtjAvE instanceof C5IM)) {
            boolean zAreEqual = C24750yX.areEqual(abstractC52807PtjAvE, C5IO.A00);
            C5I4 c5i4 = this.A01;
            if (zAreEqual) {
                SerialDescriptor serialDescriptorA00 = C5IK.A00(serialDescriptor.AlL(0), c5i4.A02);
                AbstractC52807Ptj abstractC52807PtjAvE2 = serialDescriptorA00.AvE();
                if ((abstractC52807PtjAvE2 instanceof AbstractC55417RhX) || C24750yX.areEqual(abstractC52807PtjAvE2, C55418RhY.A00)) {
                    strBD6 = serialDescriptor.BD6();
                    if (jsonElementA0K instanceof JsonObject) {
                        JsonObject jsonObject = (JsonObject) jsonElementA0K;
                        C24750yX.A0G(jsonObject, 2);
                        C55461RiH c55461RiH = new C55461RiH(null, null, c5i4, jsonObject);
                        c55461RiH.A03 = jsonObject;
                        List listA0m = AbstractC12100Xa.A0m(jsonObject.keySet());
                        c55461RiH.A02 = listA0m;
                        c55461RiH.A01 = listA0m.size() * 2;
                        c55461RiH.A00 = -1;
                        c55460RiG = c55461RiH;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c55460RiG;
                    }
                } else if (!c5i4.A00.A05) {
                    throw AbstractC53957Qjq.A02(serialDescriptorA00);
                }
            } else {
                strBD6 = serialDescriptor.BD6();
                if (jsonElementA0K instanceof JsonObject) {
                    return new C55462RiI(this.A00, null, c5i4, (JsonObject) jsonElementA0K);
                }
            }
            sbA0n = AnonymousClass001.A0n("Expected ");
            cls = JsonObject.class;
            Map map = C08O.A03;
            sbA0n.append(AbstractC069208n.A01(cls));
            sbA0n.append(", but had ");
            Class<?> cls2 = jsonElementA0K.getClass();
            C24750yX.A0G(cls2, 1);
            AnonymousClass001.A1F(AbstractC069208n.A01(cls2), " as the serialized body of ", strBD6, sbA0n);
            sbA0n.append(" at element: ");
            throw AbstractC53957Qjq.A01(jsonElementA0K.toString(), AnonymousClass001.A0e(A0H(), sbA0n), -1);
        }
        C5I4 c5i42 = this.A01;
        strBD6 = serialDescriptor.BD6();
        if (jsonElementA0K instanceof JsonArray) {
            JsonArray jsonArray = (JsonArray) jsonElementA0K;
            C24750yX.A0G(jsonArray, 2);
            C55460RiG c55460RiG2 = new C55460RiG(null, c5i42, jsonArray);
            c55460RiG2.A02 = jsonArray;
            c55460RiG2.A01 = jsonArray.size();
            c55460RiG2.A00 = -1;
            c55460RiG = c55460RiG2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c55460RiG;
        }
        sbA0n = AnonymousClass001.A0n("Expected ");
        cls = JsonArray.class;
        Map map2 = C08O.A03;
        sbA0n.append(AbstractC069208n.A01(cls));
        sbA0n.append(", but had ");
        Class<?> cls22 = jsonElementA0K.getClass();
        C24750yX.A0G(cls22, 1);
        AnonymousClass001.A1F(AbstractC069208n.A01(cls22), " as the serialized body of ", strBD6, sbA0n);
        sbA0n.append(" at element: ");
        throw AbstractC53957Qjq.A01(jsonElementA0K.toString(), AnonymousClass001.A0e(A0H(), sbA0n), -1);
    }

    @Override // p000X.InterfaceC56219RyN
    public JsonElement AN2() {
        return A0K();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean AN5() {
        if (!(this instanceof C55462RiI)) {
            return !(A0K() instanceof JsonNull);
        }
        C55462RiI c55462RiI = (C55462RiI) this;
        return !c55462RiI.A00 && ((c55462RiI.A0K() instanceof JsonNull) ^ true);
    }

    @Override // p000X.InterfaceC56098Rvo
    public void ARV(SerialDescriptor serialDescriptor) {
        Iterable iterableKeySet;
        Object obj;
        if (this instanceof C55462RiI) {
            C55462RiI c55462RiI = (C55462RiI) this;
            if (c55462RiI instanceof C55461RiH) {
                return;
            }
            C24750yX.A0G(serialDescriptor, 0);
            C5I6 c5i6 = ((AbstractC55432Rhm) c55462RiI).A02;
            if (c5i6.A0B || (serialDescriptor.AvE() instanceof C5IM)) {
                return;
            }
            C5I4 c5i4 = ((AbstractC55432Rhm) c55462RiI).A01;
            C24750yX.areEqual(serialDescriptor.AvE(), C5IL.A00);
            boolean z = c5i6.A0E;
            Set setA00 = AbstractC51140Oko.A00(serialDescriptor);
            Set setA002 = setA00;
            if (z) {
                C5I9 c5i9 = c5i4.A01;
                C5IU c5iu = C5IR.A00;
                C24750yX.A0G(c5iu, 1);
                Map mapA12 = C18N.A12(serialDescriptor, c5i9.A00);
                Object obj2 = null;
                if (mapA12 != null && (obj = mapA12.get(c5iu)) != null) {
                    obj2 = obj;
                }
                Map map = (Map) obj2;
                if (map == null || (iterableKeySet = map.keySet()) == null) {
                    iterableKeySet = C18170lm.A00;
                }
                setA002 = AbstractC061104s.A00(iterableKeySet, setA00);
            }
            JsonObject jsonObject = c55462RiI.A02;
            Iterator<String> it = jsonObject.keySet().iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                if (!setA002.contains(strA0h) && !C24750yX.areEqual(strA0h, ((AbstractC55432Rhm) c55462RiI).A00)) {
                    String string = jsonObject.toString();
                    boolean zA0Q = C24750yX.A0Q(0, strA0h, string);
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(AbstractC93724aA.A00(652));
                    sbA0k.append(strA0h);
                    sbA0k.append("'.\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.\nCurrent input: ");
                    String strA0b = AnonymousClass001.A0b(AbstractC53957Qjq.A00(-1, string), sbA0k);
                    C24750yX.A0G(strA0b, zA0Q ? 1 : 0);
                    throw new C55463RiJ(strA0b);
                }
            }
        }
    }

    @Override // p000X.InterfaceC56098Rvo
    public C5I8 BDA() {
        return this.A01.A02;
    }
}
