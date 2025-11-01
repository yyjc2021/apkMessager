package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.montage.forked.viewer.model.StoryBackgroundInfo;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.orca.R$color.C01872;
import com.google.common.collect.ImmutableList;

/* renamed from: X.5yx */
/* loaded from: classes4.dex */
public final class C127165yx extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C127185yz A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MontageCard A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A03;

    public C127165yx() {
        super("MontageCardTileComponent");
        this.A03 = true;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC49842Hl A0N() {
        return new C127195z0();
    }

    @Override // p000X.AbstractC63432tz
    public void A0W(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C49852Hm c49852Hm) {
        C24750yX.A0G(c49852Hm, 1);
        int iA05 = c49852Hm.A05();
        int iA00 = c49852Hm.A00();
        C44301x5 c44301x5 = new C44301x5();
        c44301x5.A01 = iA05;
        c44301x5.A00 = iA00;
        ((C127195z0) interfaceC49842Hl).A00 = c44301x5;
    }

    @Override // p000X.AbstractC63432tz
    public void A0Y(InterfaceC49842Hl interfaceC49842Hl, InterfaceC49842Hl interfaceC49842Hl2) {
        ((C127195z0) interfaceC49842Hl).A00 = ((C127195z0) interfaceC49842Hl2).A00;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0f() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C64Q c64q = (C64Q) obj;
        C24750yX.A0G(c64q, 1);
        C64W.A00(c64q.A03);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        StoryBackgroundInfo storyBackgroundInfo;
        ImmutableList immutableList;
        C64Q c64q = (C64Q) obj;
        FbUserSession fbUserSession = this.A00;
        MontageCard montageCard = this.A02;
        boolean z = this.A03;
        C127185yz c127185yz = this.A01;
        C44301x5 c44301x5 = ((C127195z0) interfaceC49842Hl).A00;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c64q, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(montageCard, 3);
        C24750yX.A0G(c44301x5, 7);
        int i = c44301x5.A01;
        int i2 = c44301x5.A00;
        C64S c64s = c64q.A04;
        c64s.A03 = i;
        c64s.A02 = i2;
        c64s.A0D(fbUserSession, montageCard, false, z);
        C64S.A05(AbstractC1282962h.A00(c127185yz), AbstractC1282962h.A01(c127185yz, true), c64q.A04);
        MontageMetadata montageMetadata = montageCard.A0A;
        if (montageMetadata == null || (storyBackgroundInfo = montageMetadata.A03) == null || (immutableList = storyBackgroundInfo.A00) == null || immutableList.isEmpty()) {
            return;
        }
        C0DG.A03((String) immutableList.get(0), c41681s6.A0C.getColor(C01872._name_removed__res_0x7f1802a7));
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C64Q c64q = (C64Q) obj;
        C24750yX.A0G(c64q, 1);
        C64W.A01(c64q.A03);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C127165yx c127165yx = (C127165yx) c1gb;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c127165yx.A00;
                if (fbUserSession != null) {
                    if (fbUserSession.equals(fbUserSession2)) {
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A03 == c127165yx.A03) {
                    MontageCard montageCard = this.A02;
                    MontageCard montageCard2 = c127165yx.A02;
                    if (montageCard != null) {
                        if (!montageCard.equals(montageCard2)) {
                            return false;
                        }
                    } else if (montageCard2 != null) {
                        return false;
                    }
                    C127185yz c127185yz = this.A01;
                    C127185yz c127185yz2 = c127165yx.A01;
                    if (c127185yz != null) {
                        if (!c127185yz.equals(c127185yz2)) {
                            return false;
                        }
                    } else if (c127185yz2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.DRAWABLE;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return ((HTL) AbstractC272018e.A05(436)).A0p(context, AbstractC93764aE.A08(context));
    }
}
