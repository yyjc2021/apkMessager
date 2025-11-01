package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* renamed from: X.6Ha */
/* loaded from: classes4.dex */
public final class EnumC131556Ha extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC131556Ha[] A01;
    public static final EnumC131556Ha A02;
    public static final EnumC131556Ha A03;
    public static final EnumC131556Ha A04;
    public static final EnumC131556Ha A05;
    public static final EnumC131556Ha A06;
    public static final EnumC131556Ha A07;
    public static final EnumC131556Ha A08;
    public static final EnumC131556Ha A09;
    public static final EnumC131556Ha A0A;
    public final int displayTextId;
    public Drawable drawable;
    public final int drawableResId;
    public Drawable recordDrawable;
    public final int recordDrawableResId;

    static {
        EnumC131556Ha enumC131556Ha = new EnumC131556Ha(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, -1, -1, -1);
        A08 = enumC131556Ha;
        EnumC131556Ha enumC131556Ha2 = new EnumC131556Ha("NONE", 1, -1, -1, -1);
        A04 = enumC131556Ha2;
        EnumC131556Ha enumC131556Ha3 = new EnumC131556Ha("NORMAL", 2, 2132026987, -1, -1);
        A05 = enumC131556Ha3;
        EnumC131556Ha enumC131556Ha4 = new EnumC131556Ha("VIDEO", 3, 2132026985, C01903.montage_handsfree_shutter_icon_recording, C01903.montage_handsfree_shutter_icon);
        A09 = enumC131556Ha4;
        EnumC131556Ha enumC131556Ha5 = new EnumC131556Ha("BOOMERANG", 4, 2132026984, C01892.montage_boomerang_capture_16, C01892.montage_boomerang_capture_16);
        A02 = enumC131556Ha5;
        EnumC131556Ha enumC131556Ha6 = new EnumC131556Ha("TEXT", 5, 2132026989, -1, -1);
        A07 = enumC131556Ha6;
        EnumC131556Ha enumC131556Ha7 = new EnumC131556Ha("GALLERY", 6, 2132026986, -1, -1);
        A03 = enumC131556Ha7;
        EnumC131556Ha enumC131556Ha8 = new EnumC131556Ha("SELFIE", 7, 2132026988, C01892.messenger_icons_friend_generic_32, C01892.messenger_icons_friend_generic_32);
        A06 = enumC131556Ha8;
        EnumC131556Ha enumC131556Ha9 = new EnumC131556Ha("VIDEO_CALL", 8, -1, -1, -1);
        A0A = enumC131556Ha9;
        EnumC131556Ha[] enumC131556HaArr = {enumC131556Ha, enumC131556Ha2, enumC131556Ha3, enumC131556Ha4, enumC131556Ha5, enumC131556Ha6, enumC131556Ha7, enumC131556Ha8, enumC131556Ha9};
        A01 = enumC131556HaArr;
        A00 = AbstractC269016z.A00(enumC131556HaArr);
    }

    public EnumC131556Ha(String str, int i, int i2, int i3, int i4) {
        super(str, i);
        this.displayTextId = i2;
        this.drawableResId = i3;
        this.recordDrawableResId = i4;
    }

    public static EnumC131556Ha valueOf(String str) {
        return (EnumC131556Ha) Enum.valueOf(EnumC131556Ha.class, str);
    }

    public static EnumC131556Ha[] values() {
        return (EnumC131556Ha[]) A01.clone();
    }
}
