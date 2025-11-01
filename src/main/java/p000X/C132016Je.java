package p000X;

import android.net.Uri;
import com.facebook.video.heroplayer.ipc.AudioFocusLossSettings;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.List;

/* renamed from: X.6Je */
/* loaded from: classes4.dex */
public final class C132016Je {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public long A0I;
    public long A0J;
    public long A0K;
    public InterfaceC55596RlJ A0L;
    public InterfaceC165187nV A0M;
    public C82N A0N;
    public AudioFocusLossSettings A0O;
    public EnumC115975cr A0P;
    public C103414sZ A0Q;
    public C131986Jb A0R;
    public Boolean A0S;
    public Float A0T;
    public Float A0U;
    public Integer A0V;
    public String A0W;
    public String A0X;
    public String A0Y;
    public String A0Z;
    public String A0a;
    public List A0b;
    public List A0c;
    public List A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public boolean A0o;
    public boolean A0p;
    public boolean A0q;
    public boolean A0r;
    public boolean A0s;
    public boolean A0t;
    public boolean A0u;
    public boolean A0v;
    public boolean A0w;
    public boolean A0x;
    public boolean A0y;
    public boolean A0z;
    public boolean A10;
    public boolean A11;
    public boolean A12;
    public boolean A13;
    public boolean A14;
    public boolean A15;
    public boolean A16;
    public boolean A17;
    public boolean A18;
    public boolean A19;
    public boolean A1A;
    public boolean A1B;
    public boolean A1C;

    public static String A00(C132016Je c132016Je, HeroPlayerSetting heroPlayerSetting) {
        C115445br c115445br = heroPlayerSetting.gen;
        if (c115445br.use_video_play_request_as_preload_key) {
            return AbstractC93744aC.A0s(c132016Je);
        }
        boolean z = c115445br.use_video_source_as_preload_key;
        C131986Jb c131986Jb = c132016Je.A0R;
        if (!z) {
            return c131986Jb.A0K;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        String str = c131986Jb.A0K;
        if (str != null) {
            sbA0k.append("\n\tId: ");
            sbA0k.append(str);
        }
        Uri uri = c131986Jb.A06;
        if (uri != null) {
            sbA0k.append("\n\tUri: ");
            sbA0k.append(uri);
        }
        return sbA0k.toString();
    }

    public boolean A01() {
        return this.A0R.A08 == EnumC131996Jc.DASH_LIVE;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        boolean z;
        C131986Jb c131986Jb = this.A0R;
        if (c131986Jb.A0K == null || !(obj instanceof C132016Je)) {
            return false;
        }
        C132016Je c132016Je = (C132016Je) obj;
        if (c131986Jb.equals(c132016Je.A0R) && this.A04 == c132016Je.A04 && this.A03 == c132016Je.A03) {
            z = true;
            if (this.A08 != c132016Je.A08) {
            }
        } else {
            z = false;
        }
        return this.A0x ? z && this.A0j == c132016Je.A0j : z;
    }

    public int hashCode() {
        int iHashCode = (((this.A0R.hashCode() * 31) + this.A04) * 31) + this.A08;
        if (this.A0x) {
            iHashCode = (iHashCode * 31) + (this.A0j ? 1 : 0);
        }
        return (iHashCode * 31) + this.A03;
    }
}
