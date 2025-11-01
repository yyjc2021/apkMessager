package p000X;

import android.content.Context;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.GqR, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35345GqR implements HNZ {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C32813FcY A01;
    public final /* synthetic */ C32880Fdu A02;

    public C35345GqR(Context context, C32813FcY c32813FcY, C32880Fdu c32880Fdu) {
        this.A01 = c32813FcY;
        this.A00 = context;
        this.A02 = c32880Fdu;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.HNZ
    public ImmutableList DFf(G65 g65, ImmutableList immutableList) {
        ImmutableList.Builder builder = ImmutableList.builder();
        boolean z = false;
        for (int i = 0; i < immutableList.size(); i++) {
            C32662FUg c32662FUg = (C32662FUg) immutableList.get(i);
            InterfaceC36419HRz interfaceC36419HRz = c32662FUg.A00;
            if (interfaceC36419HRz instanceof EYC) {
                User user = ((EYC) interfaceC36419HRz).A06;
                UserKey userKey = user.A0n;
                C32813FcY c32813FcY = this.A01;
                if (!userKey.equals(c32813FcY.A06) && !c32813FcY.A07.contains(user.A0n)) {
                    if (!z && c32662FUg.A01 == EnumC32537FOn.A0K) {
                        String string = this.A00.getString(2132027029);
                        C24750yX.A0G(string, 0);
                        AnonymousClass593 anonymousClass593 = new AnonymousClass593();
                        anonymousClass593.A00 = string;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builder.add((Object) anonymousClass593);
                        z = true;
                    }
                    builder.add((Object) this.A02.A00(c32813FcY.A00, ((EYC) interfaceC36419HRz).A05, user, user.A1b, GDZ.A00(user, c32813FcY.A03.A00.A0J), false));
                }
            }
        }
        return builder.build();
    }
}
