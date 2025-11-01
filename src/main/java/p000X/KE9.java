package p000X;

import android.content.res.Resources;
import android.location.Location;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.maps.FbMapViewDelegate;
import com.facebook.messaging.livelocation.xma.LiveLocationActiveXMAView;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* loaded from: classes8.dex */
public final class KE9 implements InterfaceC163777l0, InterfaceC183898l1 {
    /* JADX WARN: Removed duplicated region for block: B:117:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0181  */
    @Override // p000X.InterfaceC183898l1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AC3(View view, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) {
        I8V i8vBHs;
        String strA0t;
        CardView cardView;
        String str;
        double doubleValue;
        String strA0t2;
        UserKey userKey;
        String strA0m;
        AbstractC93754aD.A1K(fbUserSession, c181488gO);
        Message message = c181488gO.A03;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        LiveLocationActiveXMAView liveLocationActiveXMAView = (LiveLocationActiveXMAView) view;
        ThreadKey threadKey = message.A0V;
        if (threadKey == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        if (c118265hNBG0 != null) {
            i8vBHs = c118265hNBG0.BHs();
            if (i8vBHs != null) {
                strA0t = i8vBHs.A0t(2078038526);
            }
            cardView = liveLocationActiveXMAView.A01;
            if (cardView == null) {
                K0A.A02(cardView, liveLocationActiveXMAView, fbUserSession, 36);
                TreeJNI treeJNIA0L = i8vBHs != null ? i8vBHs.A0L(198931832, C58462jc.class, 1387029381) : null;
                double doubleValue2 = 0.0d;
                if (treeJNIA0L != null) {
                    doubleValue = treeJNIA0L.getDoubleValue(-1439978388);
                    doubleValue2 = treeJNIA0L.getDoubleValue(137365935);
                } else {
                    doubleValue = 0.0d;
                }
                Double d = liveLocationActiveXMAView.A09;
                if (d != null) {
                    double dDoubleValue = d.doubleValue();
                    Double d2 = liveLocationActiveXMAView.A0A;
                    if (d2 != null) {
                        double dDoubleValue2 = d2.doubleValue();
                        Location location = new Location("");
                        location.setLatitude(dDoubleValue);
                        location.setLongitude(dDoubleValue2);
                        Location location2 = new Location("");
                        location2.setLatitude(doubleValue);
                        location2.setLongitude(doubleValue2);
                        if (location.distanceTo(location2) > 1.0f) {
                            liveLocationActiveXMAView.A09 = Double.valueOf(doubleValue);
                            liveLocationActiveXMAView.A0A = Double.valueOf(doubleValue2);
                            LiveLocationActiveXMAView.A04(liveLocationActiveXMAView);
                        }
                        if (!AbstractC54002ao.A01(strA0t, liveLocationActiveXMAView.A0D)) {
                            liveLocationActiveXMAView.A0D = strA0t;
                        }
                        String strA0z = threadKey.A0z();
                        C24750yX.A0C(strA0z);
                        liveLocationActiveXMAView.A0B = strA0z;
                        HT4 ht4A0J = i8vBHs != null ? C18N.A0J(i8vBHs, C58462jc.class, -905962955, -1753023504) : null;
                        String str2 = "";
                        if (ht4A0J != null && (strA0m = ht4A0J.A0m()) != null) {
                            if (liveLocationActiveXMAView.A0E == null) {
                                User userA0f = ECI.A0f((C48332Ba) C1C7.A02(null, fbUserSession, 65744), strA0m);
                                if (userA0f == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                String str3 = userA0f.A0a.firstName;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                liveLocationActiveXMAView.A0E = str3;
                                LiveLocationActiveXMAView.A03(liveLocationActiveXMAView);
                            }
                            liveLocationActiveXMAView.A08 = C18N.A0a(strA0m);
                        }
                        JY2 jy2 = liveLocationActiveXMAView.A03;
                        if (jy2 != null && (userKey = liveLocationActiveXMAView.A08) != null) {
                            jy2.A02(userKey);
                        }
                        LiveLocationActiveXMAView.A05(liveLocationActiveXMAView);
                        if (i8vBHs != null && (strA0t2 = i8vBHs.A0t(139774286)) != null) {
                            str2 = strA0t2;
                        }
                        if (!AbstractC54002ao.A01(liveLocationActiveXMAView.A0C, str2)) {
                            liveLocationActiveXMAView.A0C = str2;
                            LiveLocationActiveXMAView.A03(liveLocationActiveXMAView);
                            Resources resources = liveLocationActiveXMAView.getResources();
                            String str4 = liveLocationActiveXMAView.A0C;
                            if (str4 == null) {
                                str4 = "";
                            }
                            liveLocationActiveXMAView.setContentDescription(AbstractC93744aC.A0l(resources, str4, 2132024768));
                        }
                        FbTextView fbTextView = liveLocationActiveXMAView.A05;
                        if (fbTextView == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        fbTextView.setText(liveLocationActiveXMAView.A0C);
                        FbMapViewDelegate fbMapViewDelegate = liveLocationActiveXMAView.A02;
                        if (fbMapViewDelegate == null) {
                            str = "mapViewDelegate";
                        } else {
                            fbMapViewDelegate.A02();
                            if (interfaceC187048r6 == null || interfaceC187048r6.B0P() == null) {
                                return;
                            }
                            MigColorScheme migColorSchemeB0P = interfaceC187048r6.B0P();
                            C24750yX.A0C(migColorSchemeB0P);
                            LinearLayout linearLayout = liveLocationActiveXMAView.A00;
                            if (linearLayout != null) {
                                AbstractC165617oR.A11(linearLayout, migColorSchemeB0P.Az7());
                            }
                            FbTextView fbTextView2 = liveLocationActiveXMAView.A04;
                            if (fbTextView2 == null) {
                                str = "locationTitleView";
                            } else {
                                AbstractC22355AkG.A16(fbTextView2, migColorSchemeB0P);
                                FbTextView fbTextView3 = liveLocationActiveXMAView.A05;
                                if (fbTextView3 != null) {
                                    ECG.A1B(fbTextView3, migColorSchemeB0P);
                                }
                                CardView cardView2 = liveLocationActiveXMAView.A01;
                                if (cardView2 != null) {
                                    cardView2.A02(migColorSchemeB0P.BPB());
                                    FbTextView fbTextView4 = liveLocationActiveXMAView.A06;
                                    if (fbTextView4 != null) {
                                        AbstractC22355AkG.A16(fbTextView4, migColorSchemeB0P);
                                        return;
                                    }
                                    str = "subtitleStop";
                                } else {
                                    str = "card";
                                }
                            }
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        i8vBHs = null;
        strA0t = null;
        cardView = liveLocationActiveXMAView.A01;
        if (cardView == null) {
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC163777l0
    public void AFM() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC183898l1
    public View AMC(ViewGroup viewGroup) {
        View viewInflate = View.inflate(viewGroup.getContext(), C01932._name_removed__res_0x7f1e0393, null);
        C24750yX.A0C(viewInflate);
        return viewInflate;
    }

    @Override // p000X.InterfaceC163777l0
    public void Csm(View view) {
        throw AnonymousClass001.A0p();
    }
}
