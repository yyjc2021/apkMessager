package p000X;

import android.content.res.Resources;
import com.facebookpay.widget.navibar.NavigationBar;

/* loaded from: classes11.dex */
public final class U5B extends AbstractC23450v7 {

    /* renamed from: $t */
    public final int f3486$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U5B(Object obj, Object obj2, int i) {
        super(obj2);
        this.f3486$t = i;
        this.A00 = obj;
    }

    public static NavigationBar A00(U5B u5b) {
        return ((MDS) u5b.A00).A05;
    }

    @Override // p000X.AbstractC23450v7
    public void A01(Object obj, Object obj2) throws Resources.NotFoundException {
        C1075453g c1075453g;
        EnumC56742STz enumC56742STz;
        SUK suk;
        InterfaceC23460v8 interfaceC23460v8;
        C0K8[] c0k8Arr;
        char c;
        switch (this.f3486$t) {
            case 0:
                for (C47721Mn6 c47721Mn6 : AbstractC12100Xa.A0x(((C58370TBw) this.A00).A00)) {
                    C24750yX.A0I(obj, obj2);
                    SUK suk2 = SUK.A02;
                    if (obj2 == suk2 || (obj == (suk = SUK.A03) && obj2 == SUK.A04)) {
                        c1075453g = c47721Mn6.A00;
                        enumC56742STz = EnumC56742STz.A02;
                        c1075453g.A01(enumC56742STz);
                    } else if (obj2 == suk || (obj == suk2 && obj2 == SUK.A04)) {
                        c1075453g = c47721Mn6.A00;
                        enumC56742STz = EnumC56742STz.A03;
                        c1075453g.A01(enumC56742STz);
                    }
                }
                return;
            case 1:
                NavigationBar navigationBarA00 = A00(this);
                if (navigationBarA00 != null) {
                    interfaceC23460v8 = navigationBarA00.A0S;
                    c0k8Arr = NavigationBar.A0g;
                    c = 14;
                    interfaceC23460v8.D61(obj2, c0k8Arr[c]);
                    return;
                }
                break;
            case 2:
                NavigationBar navigationBarA002 = A00(this);
                if (navigationBarA002 != null) {
                    interfaceC23460v8 = navigationBarA002.A0T;
                    c0k8Arr = NavigationBar.A0g;
                    c = 15;
                    interfaceC23460v8.D61(obj2, c0k8Arr[c]);
                    return;
                }
                break;
            case 3:
                NavigationBar navigationBarA003 = A00(this);
                if (navigationBarA003 != null) {
                    interfaceC23460v8 = navigationBarA003.A0N;
                    c0k8Arr = NavigationBar.A0g;
                    c = 4;
                    interfaceC23460v8.D61(obj2, c0k8Arr[c]);
                    return;
                }
                break;
            case 4:
                NavigationBar navigationBarA004 = A00(this);
                if (navigationBarA004 != null) {
                    interfaceC23460v8 = navigationBarA004.A0Q;
                    c0k8Arr = NavigationBar.A0g;
                    c = 20;
                    interfaceC23460v8.D61(obj2, c0k8Arr[c]);
                    return;
                }
                break;
            case 5:
                NavigationBar navigationBarA005 = A00(this);
                if (navigationBarA005 != null) {
                    interfaceC23460v8 = navigationBarA005.A0X;
                    c0k8Arr = NavigationBar.A0g;
                    c = '\b';
                    interfaceC23460v8.D61(obj2, c0k8Arr[c]);
                    return;
                }
                break;
            case 6:
                NavigationBar navigationBarA006 = A00(this);
                if (navigationBarA006 != null) {
                    interfaceC23460v8 = navigationBarA006.A0a;
                    c0k8Arr = NavigationBar.A0g;
                    c = 21;
                    interfaceC23460v8.D61(obj2, c0k8Arr[c]);
                    return;
                }
                break;
            case 7:
                NavigationBar navigationBarA007 = A00(this);
                if (navigationBarA007 != null) {
                    interfaceC23460v8 = navigationBarA007.A0P;
                    c0k8Arr = NavigationBar.A0g;
                    c = 17;
                    interfaceC23460v8.D61(obj2, c0k8Arr[c]);
                    return;
                }
                break;
            case 8:
                NavigationBar navigationBarA008 = A00(this);
                if (navigationBarA008 != null) {
                    interfaceC23460v8 = navigationBarA008.A0M;
                    c0k8Arr = NavigationBar.A0g;
                    c = 16;
                    interfaceC23460v8.D61(obj2, c0k8Arr[c]);
                    return;
                }
                break;
            case 9:
                NavigationBar navigationBarA009 = A00(this);
                if (navigationBarA009 != null) {
                    interfaceC23460v8 = navigationBarA009.A0W;
                    c0k8Arr = NavigationBar.A0g;
                    c = 18;
                    interfaceC23460v8.D61(obj2, c0k8Arr[c]);
                    return;
                }
                break;
            case 10:
                NavigationBar navigationBarA0010 = A00(this);
                if (navigationBarA0010 != null) {
                    interfaceC23460v8 = navigationBarA0010.A0Z;
                    c0k8Arr = NavigationBar.A0g;
                    c = 19;
                    interfaceC23460v8.D61(obj2, c0k8Arr[c]);
                    return;
                }
                break;
            case 11:
                NavigationBar navigationBarA0011 = A00(this);
                if (navigationBarA0011 != null) {
                    interfaceC23460v8 = navigationBarA0011.A0c;
                    c0k8Arr = NavigationBar.A0g;
                    c = 0;
                    interfaceC23460v8.D61(obj2, c0k8Arr[c]);
                    return;
                }
                break;
            case 12:
                NavigationBar navigationBarA0012 = A00(this);
                if (navigationBarA0012 != null) {
                    interfaceC23460v8 = navigationBarA0012.A0H;
                    c0k8Arr = NavigationBar.A0g;
                    c = 22;
                    interfaceC23460v8.D61(obj2, c0k8Arr[c]);
                    return;
                }
                break;
            case 13:
                boolean zA1U = AnonymousClass001.A1U(obj2);
                NavigationBar navigationBarA0013 = A00(this);
                if (navigationBarA0013 != null) {
                    navigationBarA0013.A0F = zA1U;
                    NavigationBar.A05(navigationBarA0013, AnonymousClass001.A1U(navigationBarA0013.A0H.BMe(NavigationBar.A0g[22])));
                    return;
                }
                break;
            case 14:
                NavigationBar navigationBarA0014 = A00(this);
                if (navigationBarA0014 != null) {
                    interfaceC23460v8 = navigationBarA0014.A0d;
                    c0k8Arr = NavigationBar.A0g;
                    c = 1;
                    interfaceC23460v8.D61(obj2, c0k8Arr[c]);
                    return;
                }
                break;
            case 15:
                NavigationBar navigationBarA0015 = A00(this);
                if (navigationBarA0015 != null) {
                    interfaceC23460v8 = navigationBarA0015.A0L;
                    c0k8Arr = NavigationBar.A0g;
                    c = 2;
                    interfaceC23460v8.D61(obj2, c0k8Arr[c]);
                    return;
                }
                break;
            case 16:
                NavigationBar navigationBarA0016 = A00(this);
                if (navigationBarA0016 != null) {
                    interfaceC23460v8 = navigationBarA0016.A0I;
                    c0k8Arr = NavigationBar.A0g;
                    c = 3;
                    interfaceC23460v8.D61(obj2, c0k8Arr[c]);
                    return;
                }
                break;
            case 17:
                NavigationBar navigationBarA0017 = A00(this);
                if (navigationBarA0017 != null) {
                    interfaceC23460v8 = navigationBarA0017.A0R;
                    c0k8Arr = NavigationBar.A0g;
                    c = 5;
                    interfaceC23460v8.D61(obj2, c0k8Arr[c]);
                    return;
                }
                break;
            case 18:
                NavigationBar navigationBarA0018 = A00(this);
                if (navigationBarA0018 != null) {
                    interfaceC23460v8 = navigationBarA0018.A0V;
                    c0k8Arr = NavigationBar.A0g;
                    c = 7;
                    interfaceC23460v8.D61(obj2, c0k8Arr[c]);
                    return;
                }
                break;
            case 19:
                NavigationBar navigationBarA0019 = A00(this);
                if (navigationBarA0019 != null) {
                    interfaceC23460v8 = navigationBarA0019.A0b;
                    c0k8Arr = NavigationBar.A0g;
                    c = '\t';
                    interfaceC23460v8.D61(obj2, c0k8Arr[c]);
                    return;
                }
                break;
            case 20:
                NavigationBar navigationBarA0020 = A00(this);
                if (navigationBarA0020 != null) {
                    interfaceC23460v8 = navigationBarA0020.A0J;
                    c0k8Arr = NavigationBar.A0g;
                    c = 6;
                    interfaceC23460v8.D61(obj2, c0k8Arr[c]);
                    return;
                }
                break;
            default:
                NavigationBar navigationBarA0021 = A00(this);
                if (navigationBarA0021 != null) {
                    interfaceC23460v8 = navigationBarA0021.A0Y;
                    c0k8Arr = NavigationBar.A0g;
                    c = '\r';
                    interfaceC23460v8.D61(obj2, c0k8Arr[c]);
                    return;
                }
                break;
        }
        C24750yX.A0O("navigationBar");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public U5B(MDS mds, int i) {
        String str;
        this.f3486$t = i;
        switch (i) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 14:
            case 15:
            case 17:
            case 18:
            case 19:
                str = null;
                break;
            case 11:
            case 12:
            case 13:
            case 16:
            default:
                str = "";
                break;
        }
        this.A00 = mds;
        super(str);
    }
}
