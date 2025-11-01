package p000X;

/* loaded from: classes8.dex */
public abstract class JI3 {
    public static final EnumC39954Ixb A00(String str) {
        String strA04 = C24750yX.A04(str);
        EnumC39954Ixb[] enumC39954IxbArrValues = EnumC39954Ixb.values();
        int length = enumC39954IxbArrValues.length;
        for (int i = 0; i < length; i++) {
            EnumC39954Ixb enumC39954Ixb = enumC39954IxbArrValues[i];
            if (C24750yX.areEqual(enumC39954Ixb.deviceName, strA04) || enumC39954Ixb.codeNames.contains(strA04)) {
                return enumC39954Ixb;
            }
        }
        return EnumC39954Ixb.A0A;
    }
}
