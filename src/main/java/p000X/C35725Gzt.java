package p000X;

import com.facebook.common.stringformat.StringFormatUtil;

/* renamed from: X.Gzt */
/* loaded from: classes7.dex */
public final class C35725Gzt implements InterfaceC36358HPj {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;

    @Override // p000X.InterfaceC36358HPj
    /* renamed from: A00 */
    public AbstractC35721Gzp Aqx(C56615SLq c56615SLq) {
        C0M4 c0m4;
        int i = c56615SLq.setField_;
        switch (i) {
            case 1:
                c0m4 = this.A01;
                break;
            case 2:
                c0m4 = this.A07;
                break;
            case 3:
            case 4:
            case 5:
                c0m4 = this.A03;
                break;
            case 6:
                c0m4 = this.A06;
                break;
            case 7:
            case 8:
                c0m4 = this.A04;
                break;
            case 9:
                c0m4 = this.A02;
                break;
            case 10:
                c0m4 = this.A00;
                break;
            case 11:
                c0m4 = this.A05;
                break;
            default:
                throw AnonymousClass001.A0T(StringFormatUtil.formatStrLocaleSafe("Unsupported payment delta type: %s", Integer.valueOf(i)));
        }
        return (AbstractC35721Gzp) c0m4.get();
    }

    @Override // p000X.InterfaceC36358HPj
    public /* bridge */ /* synthetic */ String AjW(Object obj) {
        EnumC32574FPy enumC32574FPyA00 = EnumC32574FPy.A00(((H08) obj).setField_);
        if (enumC32574FPyA00 == null) {
            return null;
        }
        return enumC32574FPyA00.name();
    }
}
