package p000X;

import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.internalprefs.presence.MessengerInternalPresenceDebugActivity;
import com.facebook.messaging.location.model.NearbyPlace;
import com.facebook.messaging.wellbeing.selfremediation.globalblock.redesign.BlockPeoplePickerActivityV2;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.GpZ */
/* loaded from: classes7.dex */
public final class C35292GpZ implements InterfaceC82763se {

    /* renamed from: $t */
    public final int f1903$t;
    public final Object A00;

    public C35292GpZ(Object obj, int i) {
        this.f1903$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC82763se
    public String BCG() {
        C273418w c273418w;
        switch (this.f1903$t) {
            case 1:
                return AbstractC93744aC.A0k(AbstractC93744aC.A05((Fragment) this.A00), 2132029776);
            case 2:
                return AbstractC76793hO.A00(53);
            case 3:
                EVU evu = (EVU) this.A00;
                return evu instanceof F0l ? evu.getString(2132024747) : AbstractC22354AkF.A0x(evu, 2132032692);
            case 4:
            case 5:
            default:
                return "";
            case 6:
                c273418w = ((C32801FcE) this.A00).A00;
                break;
            case 7:
                c273418w = ((C34111G5x) this.A00).A01;
                break;
            case 8:
                c273418w = ((C32947Ffn) this.A00).A02;
                break;
        }
        return AbstractC93744aC.A0k(AbstractC93744aC.A06(c273418w), 2132029776);
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00a2  */
    @Override // p000X.InterfaceC82763se
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CZH(String str) throws Resources.NotFoundException {
        String str2;
        C30415EMd c30415EMd;
        int length;
        C23358B5e c23358B5e;
        E9J e9j;
        int i;
        int i2;
        switch (this.f1903$t) {
            case 0:
                if (str.length() != 0) {
                    C30600EVo c30600EVo = (C30600EVo) this.A00;
                    if (!c30600EVo.A1X().A0C) {
                        c30600EVo.A1X().A0C = true;
                    }
                }
                C30600EVo c30600EVo2 = (C30600EVo) this.A00;
                C30600EVo.A04(c30600EVo2, str);
                C30600EVo.A06(c30600EVo2, false);
                return;
            case 1:
                EVh eVh = (EVh) this.A00;
                boolean zA1O = AnonymousClass001.A1O(AbstractC93744aC.A0r(str).length());
                eVh.A03 = zA1O;
                if (zA1O) {
                    C27537Cwt c27537Cwt = (C27537Cwt) C273418w.A0D(eVh.A09);
                    FbUserSession fbUserSession = eVh.A00;
                    if (fbUserSession != null) {
                        c27537Cwt.A00(eVh.A06, fbUserSession, eVh.A02, false);
                        return;
                    } else {
                        str2 = "fbUserSession";
                        C24750yX.A0O(str2);
                        throw C0RU.createAndThrow();
                    }
                }
                FvE fvE = eVh.A01;
                if (fvE != null) {
                    c30415EMd = fvE.A00;
                    c30415EMd.A0E(str);
                    return;
                }
                str2 = "listCreator";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 2:
                MessengerInternalPresenceDebugActivity messengerInternalPresenceDebugActivity = (MessengerInternalPresenceDebugActivity) this.A00;
                messengerInternalPresenceDebugActivity.A03 = str;
                if (messengerInternalPresenceDebugActivity.A01 == null) {
                    MessengerInternalPresenceDebugActivity.A1B(messengerInternalPresenceDebugActivity);
                    return;
                } else {
                    MessengerInternalPresenceDebugActivity.A1A(messengerInternalPresenceDebugActivity);
                    return;
                }
            case 3:
                EVU evu = (EVU) this.A00;
                AbstractC51642Owp abstractC51642Owp = evu.A02;
                if (abstractC51642Owp != null) {
                    abstractC51642Owp.A1a(str);
                    boolean z = evu instanceof F0m;
                    evu.A02.A1Z((!z || str.length() <= 0) ? null : new NearbyPlace(null, null, null, null, null, null, null, str, null, true, false, false));
                    if (z) {
                        F0m f0m = new C33730Fuf((F0m) evu).A00;
                        F0i f0i = f0m.A00;
                        if (f0i != null) {
                            boolean zA1T = C18O.A1T(str.length());
                            str2 = "lithoView";
                            LithoView lithoView = f0i.A00;
                            if (zA1T) {
                                if (lithoView != null) {
                                    i2 = 8;
                                    lithoView.setVisibility(i2);
                                    f0i.A09 = !zA1T;
                                }
                            } else if (lithoView != null) {
                                i2 = 0;
                                lithoView.setVisibility(i2);
                                f0i.A09 = !zA1T;
                            }
                            length = str.length();
                            str2 = "stateListener";
                            C26803Cjo c26803Cjo = f0m.A01;
                            if (length <= 0) {
                                if (c26803Cjo != null) {
                                    c23358B5e = c26803Cjo.A00;
                                    int i3 = C23358B5e.A08;
                                    e9j = c23358B5e.A01;
                                    if (e9j != null) {
                                        i = 2132020062;
                                        e9j.D5a(c23358B5e.getString(i));
                                        return;
                                    }
                                    str2 = "eventCreationContentCallback";
                                }
                            } else if (c26803Cjo != null) {
                                c23358B5e = c26803Cjo.A00;
                                int i4 = C23358B5e.A08;
                                e9j = c23358B5e.A01;
                                if (e9j != null) {
                                    i = 2132024850;
                                    e9j.D5a(c23358B5e.getString(i));
                                    return;
                                }
                                str2 = "eventCreationContentCallback";
                            }
                        } else {
                            length = str.length();
                            str2 = "stateListener";
                            C26803Cjo c26803Cjo2 = f0m.A01;
                            if (length <= 0) {
                            }
                        }
                        C24750yX.A0O(str2);
                        throw C0RU.createAndThrow();
                    }
                    return;
                }
                return;
            case 4:
                F2j.A0D((F2j) this.A00, str);
                return;
            case 5:
                if (!str.isEmpty()) {
                    F2m f2m = (F2m) this.A00;
                    if (!f2m.A0e) {
                        f2m.A0e = true;
                    }
                }
                F2m f2m2 = (F2m) this.A00;
                F2m.A0O(f2m2, str);
                f2m2.A1Y().A03(ImmutableList.copyOf((Collection) f2m2.A1A), str);
                F2m.A0R(f2m2, str);
                return;
            case 6:
                C30601EVp c30601EVp = ((BlockPeoplePickerActivityV2) ((C32801FcE) this.A00).A05).A02;
                if (c30601EVp == null) {
                    throw AnonymousClass001.A0O();
                }
                c30601EVp.A1Y(str);
                return;
            case 7:
                C34111G5x c34111G5x = (C34111G5x) this.A00;
                boolean zA1O2 = AnonymousClass001.A1O(str.length());
                c34111G5x.A0D = zA1O2;
                if (zA1O2) {
                    EVb eVb = c34111G5x.A0A;
                    ImmutableList immutableList = c34111G5x.A0B;
                    C24750yX.A0G(immutableList, 0);
                    EVb.A01(this, eVb, immutableList, false);
                    return;
                }
                c34111G5x.A0C = str;
                C33970Fz6 c33970Fz6 = c34111G5x.A09;
                if (c33970Fz6 == null) {
                    throw AnonymousClass001.A0O();
                }
                c30415EMd = c33970Fz6.A00;
                c30415EMd.A0E(str);
                return;
            default:
                C32947Ffn c32947Ffn = (C32947Ffn) this.A00;
                boolean zA1O3 = AnonymousClass001.A1O(str.length());
                c32947Ffn.A0A = zA1O3;
                if (zA1O3) {
                    EVV evv = c32947Ffn.A07;
                    if (evv != null) {
                        List list = c32947Ffn.A09;
                        C24750yX.A0G(list, 1);
                        ((GAw) evv.A07.getValue()).A00(list, false);
                        return;
                    }
                    return;
                }
                Fz8 fz8 = c32947Ffn.A06;
                if (fz8 != null) {
                    c30415EMd = fz8.A00;
                    c30415EMd.A0E(str);
                    return;
                }
                str2 = "listCreator";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
        }
    }
}
