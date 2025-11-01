package p000X;

import android.content.Intent;
import android.view.MotionEvent;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class H5N implements C4H4 {

    /* renamed from: $t */
    public final int f2013$t;
    public final Object A00;

    public H5N(Object obj, int i) {
        this.f2013$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4H4
    public void C0a(AbstractC48312Ay abstractC48312Ay) {
        switch (this.f2013$t) {
            case 0:
                InterfaceC163627kl interfaceC163627kl = ((C120385ls) this.A00).A01;
                if (interfaceC163627kl != null) {
                    interfaceC163627kl.C0Z();
                    break;
                }
                break;
            case 1:
                ((C34090G4h) this.A00).A03.A01(EnumC30323EIe.A06);
                break;
            default:
                ((EKN) this.A00).A00(false);
                break;
        }
    }

    @Override // p000X.C4H4
    public void C0d(AbstractC48312Ay abstractC48312Ay) {
        if (1 - this.f2013$t == 0) {
            C34090G4h c34090G4h = (C34090G4h) this.A00;
            synchronized (c34090G4h) {
                ImmutableMap.Builder builderA15 = ECF.A15();
                try {
                    AnonymousClass061 anonymousClass061 = c34090G4h.A02;
                    for (EHy eHy : anonymousClass061.A00()) {
                        ImmutableMap.Builder builderA152 = ECF.A15();
                        C30317EHx c30317EHx = eHy.A00;
                        builderA152.put("IdleTracker.isIdle", String.valueOf(((G0W) C273418w.A0D(c30317EHx.A02)).A01));
                        boolean zA03 = c30317EHx.A03();
                        builderA152.put("InterruptManager.isInterrupted", String.valueOf(zA03));
                        if (zA03) {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            EnumSet enumSet = c30317EHx.A04;
                            synchronized (enumSet) {
                                Iterator itA0z = C18N.A0z(enumSet);
                                while (itA0z.hasNext()) {
                                    arrayListA0t.add(((EnumC30323EIe) itA0z.next()).name());
                                }
                            }
                            C0VB.A01(arrayListA0t);
                            StringBuilder sb = new StringBuilder("{");
                            int size = arrayListA0t.size();
                            for (int i = 0; i < size; i++) {
                                sb.append((String) arrayListA0t.get(i));
                                if (i != arrayListA0t.size() - 1) {
                                    sb.append(',');
                                }
                            }
                            sb.append("}");
                            builderA152.put("InterruptManager.interrupters", C24750yX.A03(sb));
                        }
                        ECI.A1M(((G0X) C273418w.A0D(c30317EHx.A03)).A00);
                        builderA152.put("MediaLoadTracker.isSelectedMediaLoaded", String.valueOf(false));
                        builderA15.putAll(AbstractC93744aC.A0R(builderA152));
                    }
                    anonymousClass061.A01();
                    c34090G4h.A00 = builderA15.build();
                } catch (Throwable th) {
                    c34090G4h.A02.A01();
                    throw th;
                }
            }
            c34090G4h.A03.A02(EnumC30323EIe.A06);
        }
    }

    @Override // p000X.C4H4
    public void CaY(MotionEvent motionEvent) {
    }

    @Override // p000X.C4H4
    public void onActivityResult(int i, int i2, Intent intent) {
    }
}
