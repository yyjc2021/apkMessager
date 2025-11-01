package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.analytics.model.RtcListItemTrackableItem;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.8L0, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8L0 extends C8r3 {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public G3N A09;
    public AbstractC89654Ge A0A;
    public GPr A0B;
    public F37 A0C;
    public AbstractC882749i A0D;
    public String A0E;
    public List A0F;
    public List A0G;
    public Map A0H;
    public Map A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;

    public static final ImmutableList A00(C8L0 c8l0) {
        String str;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) ((!c8l0.A0J || (str = c8l0.A0E) == null || str.length() == 0) ? c8l0.A0F : c8l0.A0G));
        C24750yX.A0F(immutableListCopyOf);
        return immutableListCopyOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C8L0 c8l0) {
        C208099uJ c208099uJ;
        boolean z;
        String str;
        boolean zA0S = C8r3.A0S(c8l0);
        C78353kW c78353kW = C78343kV.A03;
        if (!zA0S) {
            AbstractC165607oQ.A1T(c78353kW, "AddParticipantsPresenter", "The view isn't present to render");
            return;
        }
        AbstractC165607oQ.A1T(c78353kW, "AddParticipantsPresenter", "renderMergedListItems");
        ImmutableList.Builder builder = ImmutableList.builder();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(A00(c8l0));
        int i = 0;
        while (c4ggA0e.hasNext()) {
            InterfaceC22215Ahs interfaceC22215Ahs = (InterfaceC22215Ahs) c4ggA0e.next();
            C24750yX.A0F(interfaceC22215Ahs);
            String str2 = interfaceC22215Ahs instanceof F36 ? "suggestion" : "unset";
            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
            C4GG c4ggA0e2 = C18N.A0e(interfaceC22215Ahs.AwK());
            int i2 = 0;
            while (c4ggA0e2.hasNext()) {
                InterfaceC163557ke interfaceC163557ke = (InterfaceC163557ke) c4ggA0e2.next();
                C24750yX.A0F(interfaceC163557ke);
                if ((!C8R2.A04(AbstractC186988qx.A00(c8l0.A05.A00)).contains(String.valueOf(interfaceC163557ke.getId()))) || (c8l0.A0J && (str = c8l0.A0E) != null && str.length() != 0)) {
                    if (hashSetA0x.add(Long.valueOf(interfaceC163557ke.getId())) || (interfaceC163557ke instanceof C1087458v)) {
                        String strValueOf = String.valueOf(interfaceC163557ke.getId());
                        C24750yX.A0G(strValueOf, 1);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        RtcListItemTrackableItem rtcListItemTrackableItem = new RtcListItemTrackableItem(FKU.A03, strValueOf, str2, i, i2);
                        AnonymousClass575 anonymousClass575 = new AnonymousClass575(interfaceC163557ke, new C5E8(new GvA(rtcListItemTrackableItem, c8l0)));
                        builderA0x.add((Object) rtcListItemTrackableItem);
                        builderA0x2.add((Object) anonymousClass575);
                        i++;
                        i2++;
                    }
                }
            }
            ImmutableList immutableListBuild = builderA0x2.build();
            if (!immutableListBuild.isEmpty()) {
                ImmutableList.m410of();
                Object objMo10or = Optional.fromNullable(c8l0.A0I.get(str2)).mo10or((Object) false);
                C24750yX.A0C(objMo10or);
                boolean zA1U = AnonymousClass001.A1U(objMo10or);
                ADU adu = new ADU();
                adu.A00 = immutableListBuild;
                adu.A02 = zA1U;
                adu.A01 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) adu);
            }
        }
        G3N g3n = c8l0.A09;
        ImmutableList immutableListA01 = C1C4.A01(builderA0x);
        synchronized (g3n) {
            AnonymousClass033 anonymousClass033 = g3n.A00;
            anonymousClass033.A08();
            Iterator<E> it = immutableListA01.iterator();
            while (it.hasNext()) {
                RtcListItemTrackableItem rtcListItemTrackableItem2 = (RtcListItemTrackableItem) it.next();
                anonymousClass033.A0C(rtcListItemTrackableItem2.Auf(), rtcListItemTrackableItem2);
            }
        }
        ImmutableList immutableListA012 = C1C4.A01(builder);
        if (C8r3.A0T(c8l0)) {
            ADX adx = (ADX) C8r3.A0O(c8l0);
            c208099uJ = new C208099uJ();
            C2N6.A06(adx);
            c208099uJ.A02 = adx.A02;
            c208099uJ.A03 = adx.A03;
            c208099uJ.A00 = adx.A00;
            c208099uJ.A01 = adx.A01;
            c208099uJ.A04 = adx.A04;
            c208099uJ.A05 = adx.A05;
            c208099uJ.A06 = adx.A06;
            c208099uJ.A07 = adx.A07;
        } else {
            c208099uJ = new C208099uJ();
        }
        c208099uJ.A07 = false;
        c208099uJ.A05 = false;
        c208099uJ.A03 = c8l0.A0L;
        c208099uJ.A02 = c8l0.A0J;
        if (AbstractC165627oS.A0d(c8l0.A01).AXR() == 24) {
            z = ((CX6) C273418w.A0D(c8l0.A02)).A03.size() > 1;
        }
        c208099uJ.A04 = z;
        c208099uJ.A06 = AbstractC165627oS.A0d(c8l0.A01).AXR() == 24;
        c208099uJ.A00 = immutableListA012;
        ADX adx2 = new ADX();
        adx2.A02 = c208099uJ.A02;
        adx2.A03 = c208099uJ.A03;
        C2N6.A07(immutableListA012, "participantSectionModels");
        adx2.A00 = immutableListA012;
        adx2.A01 = c208099uJ.A01;
        adx2.A04 = c208099uJ.A04;
        adx2.A05 = c208099uJ.A05;
        adx2.A06 = c208099uJ.A06;
        adx2.A07 = c208099uJ.A07;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c8l0.A0a(adx2);
    }

    public Context A0b() {
        if (C8r3.A0S(this)) {
            return ((InterfaceC22316Ajd) C8r3.A0N(this)).getContext();
        }
        throw C18N.A0k();
    }

    public void A0c(InterfaceC22215Ahs interfaceC22215Ahs) {
        if (A00(this).contains(interfaceC22215Ahs)) {
            this.A0K = true;
            C273418w.A0E(this.A06).execute(new RunnableC21511APn(this));
        }
    }

    public void A0d(InterfaceC22215Ahs interfaceC22215Ahs, boolean z) {
        boolean z2;
        this.A0H.put(interfaceC22215Ahs, Boolean.valueOf(z));
        if (A00(this).contains(interfaceC22215Ahs)) {
            C4GG c4ggA0e = C18N.A0e(A00(this));
            while (true) {
                if (!c4ggA0e.hasNext()) {
                    z2 = false;
                    break;
                }
                Object next = c4ggA0e.next();
                Map map = this.A0H;
                if (map.containsKey(next) && C18O.A1Y(map.get(next), true)) {
                    z2 = true;
                    break;
                }
            }
            if (this.A0L != z2) {
                this.A0L = z2;
                C78343kV.A03.A05("AddParticipantsPresenter", "isLoading: %s", AbstractC93744aC.A1a(z2));
                A01(this);
            }
        }
    }
}
