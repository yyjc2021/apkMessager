package p000X;

import java.util.List;
import org.json.JSONObject;

/* renamed from: X.68R, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C68R implements C68G {
    public static final C68R A00 = new C68R();
    public static final InterfaceC21907AcR A01 = C68S.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) throws NoSuchMethodException, SecurityException {
        InterfaceC114275Yq interfaceC114275YqBPU;
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        Object objA0H;
        Integer nullableInteger;
        C24750yX.A0G(c186328po, 0);
        C24750yX.A0G(interfaceC165077nI, 1);
        C24750yX.A0G(interfaceC21890AcA, 3);
        C24750yX.A0G(interfaceC161537hH, 4);
        C24750yX.A0G(interfaceC163177k1, 5);
        C24750yX.A0G(c6d4, 6);
        if (c6dj != 0) {
            ECS ecs = (ECS) c6dj;
            if (ecs.mResultSet.getCount() != 0 && c6dj.AZp(0) == 7 && (interfaceC114275YqBPU = c6dj.BPU()) != null && (c139056fGAgD = interfaceC114275YqBPU.AgD()) != null && (c139066fHA0E = c139056fGAgD.A0E()) != null && (objA0H = c139066fHA0E.A0H()) != null) {
                AbstractC187648sH abstractC187648sH = (AbstractC187648sH) objA0H;
                if (abstractC187648sH.A0B("__typename").hashCode() == 1792518694) {
                    JSONObject jSONObject = abstractC187648sH.A00;
                    long jOptLong = jSONObject.optLong("original_message_creation_ts");
                    long jOptLong2 = jSONObject.optLong("server_id");
                    EnumC198379Ys enumC198379Ys = (EnumC198379Ys) AbstractC93764aE.A0U(EnumC198379Ys.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, ECE.A00(574), jSONObject);
                    if (enumC198379Ys == null) {
                        enumC198379Ys = EnumC198379Ys.SIMPLE;
                    }
                    List listA01 = AbstractC187648sH.A01(jSONObject);
                    if (listA01 == null) {
                        listA01 = C17700kr.A00;
                    }
                    String strA00 = ECE.A00(69);
                    boolean zOptBoolean = jSONObject.optBoolean(strA00, AbstractC93754aD.A1T(jSONObject.optInt(strA00), 1));
                    String string = ecs.mResultSet.getString(0, 170);
                    if (string == null) {
                        return null;
                    }
                    String string2 = ((C123075qq) C272118f.A01(68528)).A01(C0RG.A01, string, null, ecs.mResultSet.getLong(0, 168)).toString();
                    if (string2 != null && (nullableInteger = ecs.mResultSet.getNullableInteger(0, 33)) != null) {
                        int iIntValue = nullableInteger.intValue();
                        Integer nullableInteger2 = ecs.mResultSet.getNullableInteger(0, 34);
                        if (nullableInteger2 != null) {
                            return new C9IN(enumC198379Ys, string2, listA01, iIntValue, nullableInteger2.intValue(), jOptLong2, jOptLong * 1000, zOptBoolean);
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
