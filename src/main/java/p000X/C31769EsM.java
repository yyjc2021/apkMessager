package p000X;

import com.facebook.presence.note.presentation.models.C0210xe2552f90;
import com.facebook.presence.note.presentation.models.NotePresentationDecoration;
import kotlinx.serialization.Serializable;
import redex.C$StoreFenceHelper;

@Serializable
/* renamed from: X.EsM */
/* loaded from: classes7.dex */
public final class C31769EsM extends C0JW {
    public static final C0210xe2552f90 Companion = new C0210xe2552f90();
    public static final C47R[] A0E = {C2WV.A00("com.facebook.presence.note.presentation.models.NotePresentationDecoration.Type", EnumC32444FKl.values()), C2WV.A00("com.facebook.presence.note.presentation.models.NotePresentationDecoration.Use", EnumC32445FKm.values()), null, null, null, null, null, null, null, null, null, null, null, null};
    public EnumC32444FKl A00 = null;
    public EnumC32445FKm A01 = null;
    public Float A02 = null;
    public Float A03 = null;
    public Float A05 = null;
    public Float A06 = null;
    public Float A07 = null;
    public String A0B = null;
    public String A0D = null;
    public Float A08 = null;
    public Float A04 = null;
    public Integer A09 = null;
    public String A0C = null;
    public Integer A0A = null;

    public C31769EsM() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final NotePresentationDecoration A00() {
        EnumC32444FKl enumC32444FKl = this.A00;
        if (enumC32444FKl == null) {
            enumC32444FKl = EnumC32444FKl.A03;
        }
        EnumC32445FKm enumC32445FKm = this.A01;
        if (enumC32445FKm == null) {
            enumC32445FKm = EnumC32445FKm.A03;
        }
        Float f = this.A02;
        float fFloatValue = f != null ? f.floatValue() : 0.0f;
        Float f2 = this.A03;
        float fFloatValue2 = f2 != null ? f2.floatValue() : 0.0f;
        Float f3 = this.A05;
        float fFloatValue3 = f3 != null ? f3.floatValue() : 0.0f;
        Float f4 = this.A06;
        float fFloatValue4 = f4 != null ? f4.floatValue() : 0.0f;
        Float f5 = this.A07;
        float fFloatValue5 = f5 != null ? f5.floatValue() : 0.0f;
        return new NotePresentationDecoration(enumC32444FKl, enumC32445FKm, this.A08, this.A04, this.A09, this.A0A, this.A0B, this.A0D, this.A0C, fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, fFloatValue5);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31769EsM) {
                C31769EsM c31769EsM = (C31769EsM) obj;
                if (this.A00 != c31769EsM.A00 || this.A01 != c31769EsM.A01 || !C24750yX.areEqual(this.A02, c31769EsM.A02) || !C24750yX.areEqual(this.A03, c31769EsM.A03) || !C24750yX.areEqual(this.A05, c31769EsM.A05) || !C24750yX.areEqual(this.A06, c31769EsM.A06) || !C24750yX.areEqual(this.A07, c31769EsM.A07) || !C24750yX.areEqual(this.A0B, c31769EsM.A0B) || !C24750yX.areEqual(this.A0D, c31769EsM.A0D) || !C24750yX.areEqual(this.A08, c31769EsM.A08) || !C24750yX.areEqual(this.A04, c31769EsM.A04) || !C24750yX.areEqual(this.A09, c31769EsM.A09) || !C24750yX.areEqual(this.A0C, c31769EsM.A0C) || !C24750yX.areEqual(this.A0A, c31769EsM.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((AnonymousClass001.A00(this.A00) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A07)) * 31) + C18P.A05(this.A0B)) * 31) + C18P.A05(this.A0D)) * 31) + AnonymousClass001.A00(this.A08)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A09)) * 31) + C18P.A05(this.A0C)) * 31) + AbstractC93734aB.A02(this.A0A);
    }
}
