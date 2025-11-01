package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonNames;

/* renamed from: X.RYn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final /* synthetic */ class C55050RYn implements Function0 {
    public final /* synthetic */ SerialDescriptor A00;
    public final /* synthetic */ C5I4 A01;

    @NeverInline
    public /* synthetic */ C55050RYn(SerialDescriptor serialDescriptor, C5I4 c5i4) {
        this.A00 = serialDescriptor;
        this.A01 = c5i4;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001b  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke() {
        boolean z;
        String[] strArrNames;
        SerialDescriptor serialDescriptor = this.A00;
        C5I4 c5i4 = this.A01;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (c5i4.A00.A08) {
            z = C24750yX.areEqual(serialDescriptor.AvE(), C55418RhY.A00);
        }
        C24750yX.areEqual(serialDescriptor.AvE(), C5IL.A00);
        int iAlP = serialDescriptor.AlP();
        for (int i = 0; i < iAlP; i++) {
            List listAlK = serialDescriptor.AlK(i);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : listAlK) {
                if (obj instanceof JsonNames) {
                    arrayListA0t.add(obj);
                }
            }
            JsonNames jsonNames = (JsonNames) AbstractC12100Xa.A0Z(arrayListA0t);
            if (jsonNames != null && (strArrNames = jsonNames.names()) != null) {
                for (String strA04 : strArrNames) {
                    if (z) {
                        strA04 = C24750yX.A04(strA04);
                    }
                    C5IR.A02(strA04, linkedHashMapA10, serialDescriptor, i);
                }
            }
            if (z) {
                C5IR.A02(C24750yX.A04(serialDescriptor.AlO(i)), linkedHashMapA10, serialDescriptor, i);
            }
        }
        return linkedHashMapA10.isEmpty() ? C05A.A0E() : linkedHashMapA10;
    }
}
