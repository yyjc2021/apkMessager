package p000X;

import android.database.Cursor;
import android.net.Uri;
import com.facebook.common.util.TriState;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerCapabilities;
import java.io.File;

/* renamed from: X.89V, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C89V {
    public static Sticker A00(Cursor cursor, C143476nB c143476nB, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20) {
        c143476nB.A01();
        String string = cursor.getString(i3);
        String string2 = cursor.getString(i15);
        String string3 = cursor.getString(i13);
        String string4 = cursor.getString(i19);
        String str = C142846m9.A06;
        Uri uriA04 = null;
        if (string4 != null) {
            try {
                uriA04 = C0C4.A04(string4);
            } catch (Exception unused) {
            }
        }
        String string5 = cursor.getString(i2);
        Uri uriA042 = null;
        if (string5 != null) {
            try {
                uriA042 = C0C4.A04(string5);
            } catch (Exception unused2) {
            }
        }
        String string6 = cursor.getString(i12);
        Uri uriA043 = null;
        if (string6 != null) {
            try {
                uriA043 = C0C4.A04(string6);
            } catch (Exception unused3) {
            }
        }
        String string7 = cursor.getString(i14);
        Uri uriA044 = null;
        if (string7 != null) {
            try {
                uriA044 = C0C4.A04(string7);
            } catch (Exception unused4) {
            }
        }
        String string8 = cursor.getString(i17);
        Uri uriA045 = null;
        if (string8 != null) {
            try {
                uriA045 = C0C4.A04(string8);
            } catch (Exception unused5) {
            }
        }
        TriState triStateFromDbValue = TriState.fromDbValue(cursor.getInt(i5));
        TriState triStateFromDbValue2 = TriState.fromDbValue(cursor.getInt(i6));
        TriState triStateFromDbValue3 = TriState.fromDbValue(cursor.getInt(i7));
        TriState triStateFromDbValue4 = TriState.fromDbValue(cursor.getInt(i11));
        TriState triStateFromDbValue5 = TriState.fromDbValue(cursor.getInt(i10));
        TriState triStateFromDbValue6 = TriState.fromDbValue(cursor.getInt(i9));
        TriState triStateFromDbValue7 = TriState.fromDbValue(cursor.getInt(i8));
        String string9 = cursor.getString(i20);
        EnumC143496nE enumC143496nE = EnumC143496nE.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        if (string9 != null) {
            enumC143496nE = (EnumC143496nE) EnumHelper.A00(string9, enumC143496nE);
        }
        boolean z = cursor.getInt(i4) == 1;
        StickerCapabilities stickerCapabilities = new StickerCapabilities(triStateFromDbValue, triStateFromDbValue2, triStateFromDbValue3, triStateFromDbValue4, triStateFromDbValue5, triStateFromDbValue6, triStateFromDbValue7);
        if (string == null) {
            C24750yX.A0F(string);
        }
        C24750yX.A0G(string, 0);
        c143476nB.A0D = string;
        if (string2 == null) {
            C24750yX.A0F(string2);
        }
        C24750yX.A0G(string2, 0);
        c143476nB.A0F = string2;
        c143476nB.A0E = string3;
        if (uriA04 == null) {
            throw AnonymousClass001.A0O();
        }
        c143476nB.A08 = uriA04;
        c143476nB.A01 = uriA042;
        c143476nB.A02 = uriA043;
        c143476nB.A04 = uriA044;
        c143476nB.A06 = uriA045;
        c143476nB.A03(stickerCapabilities);
        c143476nB.A0A = enumC143496nE;
        c143476nB.A0H = z;
        String string10 = cursor.getString(i18);
        String string11 = cursor.getString(i);
        String string12 = cursor.getString(i16);
        if (string10 != null) {
            c143476nB.A07 = Uri.fromFile(new File(string10));
        }
        if (string11 != null) {
            c143476nB.A00 = Uri.fromFile(new File(string11));
        }
        if (string12 != null) {
            c143476nB.A05 = Uri.fromFile(new File(string12));
        }
        return c143476nB.A00();
    }
}
