package p000X;

import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.Gzu */
/* loaded from: classes7.dex */
public final class C35726Gzu implements InterfaceC36358HPj {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public C0M4 A0I;
    public C0M4 A0J;
    public C0M4 A0K;
    public C0M4 A0L;
    public C0M4 A0M;
    public C0M4 A0N;
    public C0M4 A0O;
    public C0M4 A0P;
    public C0M4 A0Q;
    public C0M4 A0R;
    public C0M4 A0S;
    public C0M4 A0T;
    public C0M4 A0U;
    public C0M4 A0V;
    public C0M4 A0W;
    public C0M4 A0X;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:92:0x005d  */
    @Override // p000X.InterfaceC36358HPj
    /* renamed from: A00 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC35722Gzq Aqx(C32394FEw c32394FEw) {
        C0M4 c0m4;
        int i = c32394FEw.setField_;
        if (i == 22) {
            c0m4 = this.A0Q;
        } else if (i == 30) {
            c0m4 = this.A0P;
        } else if (i == 42) {
            c0m4 = this.A06;
        } else if (i == 51) {
            c0m4 = this.A0H;
        } else if (i == 58) {
            c0m4 = this.A0N;
        } else if (i == 32) {
            c0m4 = this.A0F;
        } else if (i != 33) {
            switch (i) {
                case 1:
                case 3:
                    c0m4 = this.A0I;
                    break;
                case 2:
                    c0m4 = this.A0G;
                    break;
                case 4:
                    c0m4 = this.A0C;
                    break;
                case 5:
                    c0m4 = this.A0D;
                    break;
                case 6:
                    c0m4 = this.A0E;
                    break;
                case 7:
                    c0m4 = this.A0S;
                    break;
                case 8:
                    c0m4 = this.A0L;
                    break;
                case 9:
                    c0m4 = this.A0K;
                    break;
                case 10:
                    c0m4 = this.A0W;
                    break;
                case 11:
                    c0m4 = this.A0U;
                    break;
                case 12:
                    c0m4 = this.A0V;
                    break;
                case 13:
                    c0m4 = this.A0R;
                    break;
                case 14:
                    c0m4 = this.A0T;
                    break;
                case 15:
                    c0m4 = this.A0M;
                    break;
                default:
                    switch (i) {
                        case 17:
                            c0m4 = this.A02;
                            break;
                        case 18:
                            c0m4 = this.A09;
                            break;
                        case 19:
                            c0m4 = this.A0O;
                            break;
                        case 20:
                            c0m4 = this.A05;
                            break;
                        default:
                            switch (i) {
                                case 25:
                                    c0m4 = this.A07;
                                    break;
                                case 26:
                                    c0m4 = this.A0J;
                                    break;
                                case 27:
                                    c0m4 = this.A08;
                                    break;
                                case 28:
                                    break;
                                default:
                                    switch (i) {
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                            c0m4 = this.A00;
                                            break;
                                        case 36:
                                            c0m4 = this.A01;
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                            c0m4 = this.A0X;
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                            c0m4 = this.A0B;
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                            c0m4 = this.A03;
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                            c0m4 = this.A04;
                                            break;
                                        default:
                                            throw AnonymousClass001.A0T(String.format("Unsupported delta type: %s", AnonymousClass001.A1Z(i)));
                                    }
                            }
                    }
            }
        } else {
            c0m4 = this.A0A;
        }
        return (AbstractC35722Gzq) c0m4.get();
    }

    @Override // p000X.InterfaceC36358HPj
    public /* bridge */ /* synthetic */ String AjW(Object obj) {
        FQ0 fq0 = (FQ0) AbstractC93744aC.A0h(FQ0.A00, ((H08) obj).setField_);
        if (fq0 == null) {
            return null;
        }
        return fq0.name();
    }
}
