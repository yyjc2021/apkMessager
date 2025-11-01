package p000X;

import android.content.Context;
import android.view.ViewOutlineProvider;
import com.facebook.litho.ComponentHost;
import com.facebook.orca.R;

/* renamed from: X.3TY, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3TY implements InterfaceC89214Ea {
    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        return null;
    }

    @Override // p000X.C4H0
    public /* synthetic */ Object ABe(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3) {
        return AbstractC50392Jv.A00(interfaceC89194Dx, this, obj, obj2, obj3);
    }

    @Override // p000X.C4H0
    public /* synthetic */ String Ajd() {
        return C29Z.A00(getClass());
    }

    @Override // p000X.C4H0
    public /* synthetic */ InterfaceC90814Lr Aux() {
        return C2GW.A00(this);
    }

    @Override // p000X.C4H0
    public boolean D95(Object obj, Object obj2, Object obj3, Object obj4) {
        return false;
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        C24750yX.A0G(interfaceC89194Dx, 1);
        DGL(obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC65272xU abstractC65272xU = (AbstractC65272xU) obj;
        C24750yX.A0G(abstractC65272xU, 1);
        boolean z = abstractC65272xU instanceof ComponentHost;
        if (z) {
            ((ComponentHost) abstractC65272xU).A0I = true;
        }
        abstractC65272xU.setVisibility(0);
        C49762Hd c49762Hd = C2Hc.A0i;
        abstractC65272xU.setOnClickListener(null);
        abstractC65272xU.setClickable(false);
        c49762Hd.A01(abstractC65272xU);
        c49762Hd.A00(abstractC65272xU);
        c49762Hd.A02(abstractC65272xU);
        if (z) {
            ((ComponentHost) abstractC65272xU).A0A = null;
        }
        abstractC65272xU.setId(-1);
        abstractC65272xU.setTag(null);
        if (z) {
            ((ComponentHost) abstractC65272xU).A02 = null;
        }
        if (abstractC65272xU.getStateListAnimator() != null) {
            abstractC65272xU.getStateListAnimator().jumpToCurrentState();
            abstractC65272xU.setStateListAnimator(null);
        }
        abstractC65272xU.setElevation(0.0f);
        abstractC65272xU.setOutlineAmbientShadowColor(-16777216);
        abstractC65272xU.setOutlineSpotShadowColor(-16777216);
        abstractC65272xU.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        abstractC65272xU.setClipToOutline(false);
        abstractC65272xU.setClipChildren(true);
        abstractC65272xU.setContentDescription(null);
        abstractC65272xU.setTooltipText(null);
        abstractC65272xU.setScaleX(1.0f);
        abstractC65272xU.setScaleY(1.0f);
        abstractC65272xU.setAlpha(1.0f);
        abstractC65272xU.setRotation(0.0f);
        abstractC65272xU.setRotationX(0.0f);
        abstractC65272xU.setRotationY(0.0f);
        abstractC65272xU.setClickable(true);
        abstractC65272xU.setLongClickable(true);
        abstractC65272xU.setFocusable(16);
        abstractC65272xU.setEnabled(true);
        abstractC65272xU.setSelected(false);
        abstractC65272xU.setForeground(null);
        abstractC65272xU.setKeyboardNavigationCluster(false);
        abstractC65272xU.setImportantForAccessibility(0);
        if (z || abstractC65272xU.getTag(R.id._name_removed__res_0x7f0b0526) != null) {
            abstractC65272xU.setTag(R.id._name_removed__res_0x7f0b0526, null);
            if (!z) {
                C0AH.A0B(abstractC65272xU, null);
            }
        }
        abstractC65272xU.setBackground(null);
        abstractC65272xU.setLayoutDirection(2);
        abstractC65272xU.setLayerType(0, null);
        C0AH.A0H(abstractC65272xU, C17700kr.A00);
        if (z) {
            ComponentHost componentHost = (ComponentHost) abstractC65272xU;
            componentHost.A0I = false;
            componentHost.A0a();
        }
    }
}
