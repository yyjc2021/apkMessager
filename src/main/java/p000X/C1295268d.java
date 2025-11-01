package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* renamed from: X.68d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1295268d implements C68G {
    public static final C1295268d A00 = new C1295268d();
    public static final InterfaceC21907AcR A01 = C5WI.A00;
    public static final Function1 A02;

    static {
        C1295368e c1295368e = C1295368e.A00;
        C24750yX.A0G(c1295368e, 0);
        A02 = new C43993Koo(13, c1295368e, new C03G());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C186288pk A00(InterfaceC165077nI interfaceC165077nI, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        C152227Af c152227AfBOq;
        C24750yX.A0G(interfaceC165077nI, 1);
        C24750yX.A0G(interfaceC163177k1, 5);
        C24750yX.A0G(c6d4, 6);
        InterfaceC113135Si interfaceC113135SiB8s = interfaceC163177k1.B8s();
        if (interfaceC113135SiB8s != null && (c152227AfBOq = interfaceC113135SiB8s.BOq()) != null) {
            ImmutableList immutableListA03 = c152227AfBOq.A03("magic_word_lengths");
            ImmutableList immutableListA032 = c152227AfBOq.A03("magic_word_offsets");
            ImmutableList immutableListA04 = c152227AfBOq.A04("magic_word_emojis");
            if (immutableListA04 != null) {
                int iMin = Math.min(immutableListA03.size(), Math.min(immutableListA032.size(), immutableListA04.size()));
                String strBIV = interfaceC165077nI.BIV(i);
                boolean z = interfaceC165077nI.Akz(i) > 0;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < iMin; i2++) {
                    Number number = (Number) immutableListA032.get(i2);
                    Number number2 = (Number) immutableListA03.get(i2);
                    if (number.intValue() < 0 || number2.intValue() <= 0) {
                        C18960nH.A0G("MagicWordsFromBlobMetadataAdder", "Invalid Magic word metadata");
                    } else {
                        int iIntValue = number.intValue();
                        int iIntValue2 = number2.intValue();
                        E e = immutableListA04.get(i2);
                        C24750yX.A0C(e);
                        C7JL c7jl = new C7JL(iIntValue, iIntValue2, (String) e);
                        Context contextA00 = FbInjector.A00();
                        C24750yX.A0C(contextA00);
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                        FbUserSession fbUserSession = C19p.A07;
                        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                        if (!z || ((C209269xF) A02.invoke(C18N.A17(c6d4.A0G, c6d4.A0H))).A01(fbUserSessionA06, c7jl, strBIV)) {
                            arrayList.add(c7jl);
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    return new C186288pk(arrayList, 0);
                }
            }
        }
        return null;
    }

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        return A00(interfaceC165077nI, interfaceC163177k1, c6d4, i);
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return 80;
    }
}
