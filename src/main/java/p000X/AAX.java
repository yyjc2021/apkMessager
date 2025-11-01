package p000X;

import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.google.common.collect.ImmutableList;

/* loaded from: classes5.dex */
public final class AAX implements InterfaceC44421KwP {
    public final /* synthetic */ C175468Ha A00;

    public AAX(C175468Ha c175468Ha) {
        this.A00 = c175468Ha;
    }

    @Override // p000X.InterfaceC44421KwP
    public void CCN(String str, Throwable th) {
        C24750yX.A0G(str, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a8  */
    @Override // p000X.InterfaceC44421KwP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CCq(EffectItem effectItem) {
        C8I3 c8i3;
        C24750yX.A0G(effectItem, 0);
        C175468Ha c175468Ha = this.A00;
        C0M4 c0m4 = c175468Ha.A06.A00;
        if (((C8HU) c0m4.get()).A04(((BaseItem) effectItem).A09) != null || (c8i3 = ((BaseItem) effectItem).A04) == C8I3.AVATAR_EFFECT) {
            return;
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        builderA0x.add((Object) effectItem);
        if (c8i3 == null) {
            C0M4 c0m42 = c175468Ha.A07.A00;
            builderA0x.addAll(((C175608Hp) c0m42.get()).A0A);
            C175608Hp c175608Hp = (C175608Hp) c0m42.get();
            ImmutableList immutableListBuild = builderA0x.build();
            C24750yX.A0G(immutableListBuild, 0);
            c175608Hp.A0A = immutableListBuild;
        } else {
            int iOrdinal = c8i3.ordinal();
            if (iOrdinal == 5) {
                C0M4 c0m43 = c175468Ha.A07.A00;
                builderA0x.addAll(((C175608Hp) c0m43.get()).A05);
                C175608Hp c175608Hp2 = (C175608Hp) c0m43.get();
                ImmutableList immutableListBuild2 = builderA0x.build();
                C24750yX.A0G(immutableListBuild2, 0);
                c175608Hp2.A05 = immutableListBuild2;
            } else if (iOrdinal == 13) {
                C0M4 c0m44 = c175468Ha.A07.A00;
                builderA0x.addAll(((C175608Hp) c0m44.get()).A0D);
                C175608Hp c175608Hp3 = (C175608Hp) c0m44.get();
                ImmutableList immutableListBuild3 = builderA0x.build();
                C24750yX.A0G(immutableListBuild3, 0);
                c175608Hp3.A0D = immutableListBuild3;
            } else if (iOrdinal == 14) {
                C0M4 c0m45 = c175468Ha.A07.A00;
                if (((C175608Hp) c0m45.get()).A06.size() > 0) {
                    builderA0x.addAll(((C175608Hp) c0m45.get()).A06);
                    ((C175608Hp) c0m45.get()).A01(builderA0x.build());
                }
            }
        }
        ((C8HU) c0m4.get()).A08();
    }
}
