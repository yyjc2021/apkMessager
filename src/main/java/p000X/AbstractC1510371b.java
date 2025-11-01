package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.71b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1510371b {
    /* JADX WARN: Type inference failed for: r0v1, types: [X.71c] */
    public static final C1510471c A00(InterfaceC163917lH interfaceC163917lH, InterfaceC163917lH... interfaceC163917lHArr) {
        C24750yX.A0G(interfaceC163917lH, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) interfaceC163917lH);
        for (InterfaceC163917lH interfaceC163917lH2 : interfaceC163917lHArr) {
            if (interfaceC163917lH2 != null) {
                builder.add((Object) interfaceC163917lH2);
            }
        }
        final ImmutableList immutableListBuild = builder.build();
        if (immutableListBuild == null) {
            C24750yX.A0F(immutableListBuild);
        }
        return new InterfaceC163917lH(immutableListBuild) { // from class: X.71c
            public final ImmutableList A00;

            {
                C24750yX.A0G(immutableListBuild, 1);
                this.A00 = immutableListBuild;
            }

            @Override // p000X.InterfaceC163917lH
            public void render(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
                C24750yX.A0G(c137236bs, 0);
                C24750yX.A0G(interfaceC1518978u, 1);
                C24750yX.A0G(capabilities, 2);
                Iterator<E> it = this.A00.iterator();
                while (it.hasNext()) {
                    ((InterfaceC163917lH) it.next()).render(c137236bs, interfaceC1518978u, capabilities);
                }
            }

            @Override // p000X.InterfaceC163917lH
            public void renderSync(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
                C24750yX.A0G(c137236bs, 0);
                C24750yX.A0G(interfaceC1518978u, 1);
                C24750yX.A0G(capabilities, 2);
                Iterator<E> it = this.A00.iterator();
                while (it.hasNext()) {
                    ((InterfaceC163917lH) it.next()).renderSync(c137236bs, interfaceC1518978u, capabilities);
                }
            }
        };
    }
}
