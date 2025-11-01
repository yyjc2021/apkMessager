package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.google.common.base.Charsets;
import dalvik.annotation.optimization.NeverInline;
import java.nio.charset.Charset;

/* renamed from: X.48U */
/* loaded from: classes3.dex */
public abstract class C48U extends AbstractC877946x {
    public final StaticUnitConfig A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C48U(Parcel parcel) {
        super(parcel);
        C24750yX.A0G(parcel, 1);
        Parcelable parcelableA07 = C18O.A07(parcel, getClass());
        if (parcelableA07 == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        this.A00 = (StaticUnitConfig) parcelableA07;
    }

    @Override // p000X.AbstractC877946x
    public long A00() {
        Charset charset;
        L78 l78A00 = AbstractC877946x.A02.A00();
        StaticUnitConfig staticUnitConfig = this.A00;
        String str = staticUnitConfig.A01;
        if (str == null) {
            String str2 = staticUnitConfig.A03;
            charset = Charsets.UTF_8;
            l78A00.A01(str2, charset);
            EnumC477528g enumC477528g = super.A00;
            if (enumC477528g != null) {
                str = enumC477528g.analyticsString;
            }
            return l78A00.A03().A03();
        }
        charset = Charsets.UTF_8;
        l78A00.A01(str, charset);
        return l78A00.A03().A03();
    }

    @Override // p000X.AbstractC877946x
    public String A01() {
        StaticUnitConfig staticUnitConfig = this.A00;
        String str = staticUnitConfig.A01;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder(staticUnitConfig.A03);
        EnumC477528g enumC477528g = super.A00;
        if (enumC477528g != null) {
            sb.append(":");
            sb.append(enumC477528g.analyticsString);
        }
        String string = sb.toString();
        C24750yX.A0C(string);
        return string;
    }

    @Override // p000X.AbstractC877946x
    public void A02(C29I c29i) {
        super.A02(c29i);
        StaticUnitConfig staticUnitConfig = this.A00;
        c29i.A09 = staticUnitConfig.A04;
        c29i.A06 = staticUnitConfig.A02;
        c29i.A04 = Boolean.valueOf(staticUnitConfig.A05);
    }

    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeSerializable(super.A00);
        parcel.writeParcelable(AxD(), i);
        parcel.writeParcelable(this.A00, i);
    }

    public C48U(EnumC477528g enumC477528g, StaticUnitConfig staticUnitConfig) {
        super(enumC477528g);
        this.A00 = staticUnitConfig;
    }
}
