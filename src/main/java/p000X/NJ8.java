package p000X;

import android.os.Handler;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

/* loaded from: classes9.dex */
public abstract class NJ8 {
    public static final Set A00 = AbstractC23750vr.A07(EnumC46581MGk.A03, EnumC46581MGk.A04, EnumC46581MGk.A0A);

    /* JADX WARN: Removed duplicated region for block: B:48:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(EnumC46581MGk enumC46581MGk, NG9 ng9) {
        BTP btp = new BTP(enumC46581MGk, C0RG.A01);
        LVK lvk = ng9.A0M;
        if (lvk != null) {
            C03G c03gA0x = AbstractC22352AkD.A0x();
            C24750yX.A0G(ng9.A0D, 0);
            LJ5 lj5 = new LJ5();
            M1G m1g = ((LVJ) lvk).A02;
            if (m1g == null) {
                AbstractC44810L6p.A14();
                throw C0RU.createAndThrow();
            }
            m1g.A01(lj5);
            c03gA0x.element = lj5;
            InterfaceC50550OYb interfaceC50550OYb = ng9.A0L;
            if (!AbstractC47059Mbd.A00(ng9)) {
                C48125MuD c48125MuD = C48125MuD.A05;
                if (c48125MuD != null) {
                    boolean z = c48125MuD.A01 != null;
                    if (C18N.A1X(ng9.A0D.A00, 36311728002240240L)) {
                        AbstractC42681u7.A02(null, null, new C22797Arp(interfaceC50550OYb, ng9, btp, lj5, null, 1, z), ng9.A0T, 3);
                    } else {
                        NHB.A01(lj5, ng9, btp, z);
                    }
                }
            }
            LJ5 lj52 = (LJ5) c03gA0x.element;
            if (lj52 != null && !AbstractC47059Mbd.A00(ng9)) {
                if (C18N.A1X(ng9.A0D.A00, 36311728002240240L)) {
                    AbstractC42681u7.A02(null, null, new L74(lj52, ng9, null, 46), ng9.A0T, 3);
                } else {
                    NHB.A00(lj52, ng9);
                }
            }
            Object obj = c03gA0x.element;
            L8D l8d = new L8D(7, ng9, btp, c03gA0x);
            if (AbstractC44810L6p.A1T(ng9.A0D, AbstractC99644l3.A0E)) {
                AbstractC42681u7.A02(null, null, new C22389Akp(obj, l8d, ng9, (InterfaceC09350Kg) null, 27), ng9.A0S, 3);
                return;
            }
            Handler handlerA09 = AnonymousClass001.A09();
            CompletableFuture completableFuture = new CompletableFuture();
            completableFuture.thenApplyAsync((Function) new HGV(new C43772Kku(25, handlerA09, l8d), 0));
            AbstractC42681u7.A02(null, null, new C22389Akp(obj, completableFuture, ng9, (InterfaceC09350Kg) null, 28), ng9.A0S, 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(EnumC46581MGk enumC46581MGk, NG9 ng9, int i) {
        boolean z;
        C46100LqB c46100LqB = ng9.A07.A02;
        if (c46100LqB.A05 == null) {
            z = c46100LqB.A04 != null;
        }
        if ((A00.contains(enumC46581MGk) || z) && i == 1) {
            if (AbstractC44810L6p.A1T(ng9.A0D, AbstractC99644l3.A0E)) {
                AbstractC42681u7.A02(null, null, new L74(enumC46581MGk, ng9, null, 43), ng9.A0S, 3);
            } else {
                A00(enumC46581MGk, ng9);
            }
        }
    }
}
