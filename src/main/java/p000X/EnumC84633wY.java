package p000X;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.3wY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC84633wY implements U9Q {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC84633wY[] A01;

    @Deprecated(level = EnumC12680ac.A04, message = "This token is not compliant with Accessibility and color contrast standards, and has been deprecated. Please select a different token using our migration guide here: https://www.internalfb.com/intern/wiki/?fbid=1044767683665601")
    public static final EnumC84633wY A02;
    public final EnumC41031qn dspUsageColor;

    static {
        EnumC84633wY enumC84633wY = new EnumC84633wY(EnumC41031qn.A2W);
        A02 = enumC84633wY;
        EnumC84633wY[] enumC84633wYArr = {enumC84633wY};
        A01 = enumC84633wYArr;
        A00 = AbstractC269016z.A00(enumC84633wYArr);
    }

    public EnumC84633wY(EnumC41031qn enumC41031qn) {
        this.dspUsageColor = enumC41031qn;
    }

    public static EnumC84633wY valueOf(String str) {
        return (EnumC84633wY) Enum.valueOf(EnumC84633wY.class, str);
    }

    public static EnumC84633wY[] values() {
        return (EnumC84633wY[]) A01.clone();
    }

    @Override // p000X.U9Q
    public int AiN() {
        return C41041qo.A00.A01(this.dspUsageColor, true);
    }

    @Override // p000X.U9Q
    public int Aw8() {
        return C41041qo.A00.A01(this.dspUsageColor, false);
    }
}
