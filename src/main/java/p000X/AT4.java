package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* loaded from: classes5.dex */
public final class AT4 implements Runnable {
    public static final String __redex_internal_original_name = "FbGrootPlayer$onAudioVolumeChange$1";
    public final /* synthetic */ C167327sI A00;
    public final /* synthetic */ Integer A01;

    public AT4(C167327sI c167327sI, Integer num) {
        this.A00 = c167327sI;
        this.A01 = num;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00dd A[PHI: r4
      0x00dd: PHI (r4v5 boolean) = (r4v4 boolean), (r4v6 boolean) binds: [B:38:0x00db, B:43:0x00e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f A[PHI: r4
      0x002f: PHI (r4v8 boolean) = (r4v5 boolean), (r4v6 boolean), (r4v4 boolean) binds: [B:46:0x00f5, B:43:0x00e9, B:8:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws NumberFormatException {
        boolean z;
        int i;
        C167327sI c167327sI = this.A00;
        Integer num = this.A01;
        int i2 = ((C105724xx) c167327sI.A0x.get()).A00;
        if (C167327sI.A0n(c167327sI)) {
            C1735288l c1735288l = c167327sI.A1K;
            float fA0w = c167327sI.A0w();
            float f = i2;
            boolean zA0n = C167327sI.A0n(c167327sI);
            String str = EnumC105054wK.A2g.value;
            boolean z2 = true;
            if (zA0n) {
                if (fA0w <= 0.0f || f <= 0.0f) {
                }
                i = 2;
                if (c1735288l.A00.getAndSet(z2) != z2) {
                    c1735288l.A01(AbstractC165647oU.A0J(i, z2));
                }
            } else if (fA0w > 0.0f) {
                if (C24750yX.areEqual(str, "autoplay_initiated")) {
                    i = 1;
                } else {
                    i = Integer.MIN_VALUE;
                    if (C24750yX.areEqual(str, "user_initiated")) {
                        i = 2;
                    }
                }
                if (c1735288l.A00.getAndSet(z2) != z2) {
                }
            }
            z2 = false;
            if (zA0n) {
            }
        }
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(c167327sI);
        if (interfaceC22337AjyA0a != null) {
            z = interfaceC22337AjyA0a.isPlaying();
        }
        C50977Ohx c50977OhxA0Z = AbstractC165617oR.A0Z(c167327sI);
        AbstractC93754aD.A14(c167327sI.A0o);
        ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343436996388811L);
        C7V8 c7v8 = C7V8.$redex_init_class;
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1 && iIntValue != 2) {
                return;
            }
            c167327sI.A0U.set(i2 == 0);
            if (!z || c50977OhxA0Z == null) {
                return;
            }
            c50977OhxA0Z.A0c.A0e(c50977OhxA0Z.A0V, c50977OhxA0Z.A13, c50977OhxA0Z.A17, c50977OhxA0Z.A08, c50977OhxA0Z.A18, EnumC105054wK.A2g.value, c50977OhxA0Z.A08.A0u, c50977OhxA0Z.A0d.Ahp(), i2);
        } else {
            if (i2 <= 0) {
                return;
            }
            c167327sI.A0U.set(false);
            if (!z || c50977OhxA0Z == null) {
                return;
            }
            c50977OhxA0Z.A0c.A0f(c50977OhxA0Z.A0V, c50977OhxA0Z.A13, c50977OhxA0Z.A17, c50977OhxA0Z.A08, c50977OhxA0Z.A18, EnumC105054wK.A2g.value, c50977OhxA0Z.A08.A0u, c50977OhxA0Z.A0d.Ahp(), i2);
        }
        C1735788r c1735788r = c167327sI.A1L;
        C6Jh c6Jh = new C6Jh();
        c6Jh.A04("system_volume", Double.valueOf(i2));
        c1735788r.A01(c6Jh);
    }
}
