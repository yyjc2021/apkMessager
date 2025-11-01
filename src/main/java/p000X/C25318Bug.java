package p000X;

import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bug, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25318Bug extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    public C25318Bug() {
        super("MigBloksUriProfileImage");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = ((C4b5) obj).A00;
            View.OnClickListener onClickListener = ((C25318Bug) c4aq).A00;
            if (onClickListener != null) {
                onClickListener.onClick(view);
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        EnumC53342Zk enumC53342Zk;
        MigColorScheme migColorScheme = this.A01;
        String str = this.A04;
        String str2 = this.A03;
        String str3 = this.A02;
        View.OnClickListener onClickListener = this.A00;
        AbstractC93764aE.A0k(0, c41681s6, str2, str3);
        C57392hg c57392hgA05 = C56852gf.A05(c41681s6);
        c57392hgA05.A2R(migColorScheme);
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        c57392hgA05.A2P(C0C4.A04(str));
        c57392hgA05.A2Q(AbstractC26229CZl.A00(str2));
        switch (str3.hashCode()) {
            case -1012222381:
                if (str3.equals("online")) {
                    enumC53342Zk = EnumC53342Zk.A03;
                    break;
                }
                throw AbstractC10760Rg.A04("Unsupported badge type: ", str3);
            case -906273929:
                if (str3.equals("secure")) {
                    enumC53342Zk = EnumC53342Zk.A0K;
                    break;
                }
                throw AbstractC10760Rg.A04("Unsupported badge type: ", str3);
            case 3387192:
                if (str3.equals("none")) {
                    enumC53342Zk = EnumC53342Zk.A0G;
                    break;
                }
                throw AbstractC10760Rg.A04("Unsupported badge type: ", str3);
            case 28903346:
                if (str3.equals("instagram")) {
                    enumC53342Zk = EnumC53342Zk.A0C;
                    break;
                }
                throw AbstractC10760Rg.A04("Unsupported badge type: ", str3);
            case 497130182:
                if (str3.equals("facebook")) {
                    enumC53342Zk = EnumC53342Zk.A0A;
                    break;
                }
                throw AbstractC10760Rg.A04("Unsupported badge type: ", str3);
            default:
                throw AbstractC10760Rg.A04("Unsupported badge type: ", str3);
        }
        c57392hgA05.A01.A06 = enumC53342Zk;
        c57392hgA05.A1a(onClickListener != null ? c41681s6.A0B(C25318Bug.class, "MigBloksUriProfileImage") : null);
        return c57392hgA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01, this.A03, this.A04};
    }
}
