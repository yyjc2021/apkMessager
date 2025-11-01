package p000X;

/* renamed from: X.FnH, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33301FnH {
    public static final String A00(String str) {
        EnumC32534FOk enumC32534FOk;
        if (C24750yX.areEqual(str, EnumC32535FOl.A04._loggingName)) {
            enumC32534FOk = EnumC32534FOk.A04;
        } else if (C24750yX.areEqual(str, EnumC32535FOl.A09._loggingName)) {
            enumC32534FOk = EnumC32534FOk.A06;
        } else if (C24750yX.areEqual(str, EnumC32535FOl.A0C._loggingName)) {
            enumC32534FOk = EnumC32534FOk.A08;
        } else if (C24750yX.areEqual(str, EnumC32535FOl.A0D._loggingName)) {
            enumC32534FOk = EnumC32534FOk.A09;
        } else if (C24750yX.areEqual(str, EnumC32535FOl.A03._loggingName)) {
            enumC32534FOk = EnumC32534FOk.A03;
        } else if (C24750yX.areEqual(str, EnumC32535FOl.A0F._loggingName) || C24750yX.areEqual(str, EnumC32535FOl.A0G._loggingName)) {
            enumC32534FOk = EnumC32534FOk.A0A;
        } else if (C24750yX.areEqual(str, EnumC32535FOl.A02._loggingName)) {
            enumC32534FOk = EnumC32534FOk.A02;
        } else if (C24750yX.areEqual(str, EnumC32535FOl.A0E._loggingName)) {
            enumC32534FOk = EnumC32534FOk.A0B;
        } else if (C24750yX.areEqual(str, EnumC32535FOl.A08._loggingName)) {
            enumC32534FOk = EnumC32534FOk.A05;
        } else {
            if (!C24750yX.areEqual(str, EnumC32535FOl.A0B._loggingName)) {
                return null;
            }
            enumC32534FOk = EnumC32534FOk.A07;
        }
        return enumC32534FOk._loggingName;
    }
}
