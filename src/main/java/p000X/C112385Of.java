package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.msys.cql.dataclasses.ReadOnlyMessageMetadataDataclassAdapter;
import com.facebook.tigon.tigonhuc.HucClient;
import kotlin.jvm.functions.Function0;

/* renamed from: X.5Of, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C112385Of extends ECS implements InterfaceC165077nI {
    public ReadOnlyMessageMetadataDataclassAdapter A00;

    @Override // p000X.InterfaceC165077nI
    public String AXK(int i) {
        return this.mResultSet.getString(i, 118);
    }

    @Override // p000X.InterfaceC165077nI
    public Integer AYD(int i) {
        return this.mResultSet.getNullableInteger(i, 8);
    }

    @Override // p000X.InterfaceC165077nI
    public Integer AYE(int i) {
        return this.mResultSet.getNullableInteger(i, 4);
    }

    @Override // p000X.InterfaceC165077nI
    public Long AYF(int i) {
        return this.mResultSet.getNullableLong(i, 7);
    }

    @Override // p000X.InterfaceC165077nI
    public String AYG(int i) {
        return this.mResultSet.getString(i, 5);
    }

    @Override // p000X.InterfaceC165077nI
    public String AYH(int i) {
        return this.mResultSet.getString(i, 6);
    }

    @Override // p000X.InterfaceC165077nI
    public String AYI(int i) {
        return this.mResultSet.getString(i, 3);
    }

    @Override // p000X.InterfaceC165077nI
    public String AYJ(int i) {
        return this.mResultSet.getString(i, 1);
    }

    @Override // p000X.InterfaceC165077nI
    public int AaK(int i) {
        return this.mResultSet.getInteger(i, 9);
    }

    @Override // p000X.InterfaceC165077nI
    public String AcG(int i) {
        return this.mResultSet.getString(i, 91);
    }

    @Override // p000X.InterfaceC165077nI
    public int Akz(int i) {
        return this.mResultSet.getInteger(i, 105);
    }

    @Override // p000X.InterfaceC165077nI
    public Integer Apd(int i) {
        return this.mResultSet.getNullableInteger(i, 100);
    }

    @Override // p000X.InterfaceC165077nI
    public String Ape(int i) {
        return this.mResultSet.getString(i, 123);
    }

    @Override // p000X.InterfaceC165077nI
    public String Apf(int i) {
        return this.mResultSet.getString(i, 122);
    }

    @Override // p000X.InterfaceC165077nI
    public Long Aq9(int i) {
        return this.mResultSet.getNullableLong(i, 130);
    }

    @Override // p000X.InterfaceC165077nI
    public String Aqg(int i) {
        return this.mResultSet.getString(i, 22);
    }

    @Override // p000X.InterfaceC165077nI
    public Integer Aqj(int i) {
        return this.mResultSet.getNullableInteger(i, 23);
    }

    @Override // p000X.InterfaceC165077nI
    public Integer Arr(int i) {
        return this.mResultSet.getNullableInteger(i, 12);
    }

    @Override // p000X.InterfaceC165077nI
    public Long Awl(int i) {
        return this.mResultSet.getNullableLong(i, 37);
    }

    @Override // p000X.InterfaceC165077nI
    public Long Awn(int i) {
        return this.mResultSet.getNullableLong(i, 117);
    }

    @Override // p000X.InterfaceC165077nI
    public String Axe(int i) {
        return this.mResultSet.getString(i, 102);
    }

    @Override // p000X.InterfaceC165077nI
    public String Axf(int i) {
        return this.mResultSet.getString(i, 101);
    }

    @Override // p000X.InterfaceC165077nI
    public String Ayr(int i) {
        return this.mResultSet.getString(i, 16);
    }

    @Override // p000X.InterfaceC165077nI
    public String Ays(int i) {
        return this.mResultSet.getString(i, 17);
    }

    @Override // p000X.InterfaceC165077nI
    public String Ayt(int i) {
        return this.mResultSet.getString(i, 18);
    }

    @Override // p000X.InterfaceC165077nI
    public String Ayv(int i) {
        return this.mResultSet.getString(i, 19);
    }

    @Override // p000X.InterfaceC165077nI
    public int AzB(int i) {
        return this.mResultSet.getInteger(i, 89);
    }

    @Override // p000X.InterfaceC165077nI
    public int AzC(int i) {
        return this.mResultSet.getInteger(i, 88);
    }

    @Override // p000X.InterfaceC165077nI
    public int AzH(int i) {
        return this.mResultSet.getInteger(i, 32);
    }

    @Override // p000X.InterfaceC165077nI
    public int AzI(int i) {
        return this.mResultSet.getInteger(i, 33);
    }

    @Override // p000X.InterfaceC165077nI
    public Long AzK(int i) {
        return this.mResultSet.getNullableLong(i, 30);
    }

    @Override // p000X.InterfaceC165077nI
    public String AzS(int i) {
        return this.mResultSet.getString(i, 20);
    }

    @Override // p000X.InterfaceC165077nI
    public int Aza(int i) {
        return this.mResultSet.getInteger(i, 92);
    }

    @Override // p000X.InterfaceC165077nI
    public int Azp(int i) {
        return this.mResultSet.getInteger(i, 90);
    }

    @Override // p000X.InterfaceC165077nI
    public int Azs(int i) {
        return this.mResultSet.getInteger(i, 24);
    }

    @Override // p000X.InterfaceC165077nI
    public Integer Azt(int i) {
        return this.mResultSet.getNullableInteger(i, 31);
    }

    @Override // p000X.InterfaceC165077nI
    public String B31(int i) {
        return this.mResultSet.getString(i, 36);
    }

    @Override // p000X.InterfaceC165077nI
    public Long B5k(int i) {
        return this.mResultSet.getNullableLong(i, 103);
    }

    @Override // p000X.InterfaceC165077nI
    public int B6m(int i) {
        return this.mResultSet.getInteger(i, 99);
    }

    @Override // p000X.InterfaceC165077nI
    public long B7R(int i) {
        return this.mResultSet.getLong(i, 84);
    }

    @Override // p000X.InterfaceC165077nI
    public InterfaceC113135Si B8u(final int i) {
        ReadOnlyMessageMetadataDataclassAdapter readOnlyMessageMetadataDataclassAdapter = this.A00;
        if (readOnlyMessageMetadataDataclassAdapter == null) {
            readOnlyMessageMetadataDataclassAdapter = new ReadOnlyMessageMetadataDataclassAdapter();
            this.A00 = readOnlyMessageMetadataDataclassAdapter;
        }
        return (InterfaceC113135Si) readOnlyMessageMetadataDataclassAdapter.getNullableAdaptedObject(i, new Function0() { // from class: X.5Sh
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                C112385Of c112385Of = this.A01;
                return c112385Of.mResultSet.getString(i, MinidumpReader.MODULE_FULL_SIZE);
            }
        });
    }

    @Override // p000X.InterfaceC165077nI
    public String B9v(int i) {
        return this.mResultSet.getString(i, 44);
    }

    @Override // p000X.InterfaceC165077nI
    public Long B9w(int i) {
        return this.mResultSet.getNullableLong(i, 45);
    }

    @Override // p000X.InterfaceC165077nI
    public Integer B9x(int i) {
        return this.mResultSet.getNullableInteger(i, 46);
    }

    @Override // p000X.InterfaceC165077nI
    public Long B9y(int i) {
        return this.mResultSet.getNullableLong(i, 50);
    }

    @Override // p000X.InterfaceC165077nI
    public Integer B9z(int i) {
        return this.mResultSet.getNullableInteger(i, 51);
    }

    @Override // p000X.InterfaceC165077nI
    public Integer BA0(int i) {
        return this.mResultSet.getNullableInteger(i, 52);
    }

    @Override // p000X.InterfaceC165077nI
    public String BA1(int i) {
        return this.mResultSet.getString(i, 53);
    }

    @Override // p000X.InterfaceC165077nI
    public String BA2(int i) {
        return this.mResultSet.getString(i, 54);
    }

    @Override // p000X.InterfaceC165077nI
    public String BA3(int i) {
        return this.mResultSet.getString(i, 55);
    }

    @Override // p000X.InterfaceC165077nI
    public String BA4(int i) {
        return this.mResultSet.getString(i, 57);
    }

    @Override // p000X.InterfaceC165077nI
    public int BA5(int i) {
        return this.mResultSet.getInteger(i, 58);
    }

    @Override // p000X.InterfaceC165077nI
    public String BA6(int i) {
        return this.mResultSet.getString(i, 59);
    }

    @Override // p000X.InterfaceC165077nI
    public Long BA7(int i) {
        return this.mResultSet.getNullableLong(i, 60);
    }

    @Override // p000X.InterfaceC165077nI
    public String BA8(int i) {
        return this.mResultSet.getString(i, 62);
    }

    @Override // p000X.InterfaceC165077nI
    public Integer BA9(int i) {
        return this.mResultSet.getNullableInteger(i, 63);
    }

    @Override // p000X.InterfaceC165077nI
    public Integer BAA(int i) {
        return this.mResultSet.getNullableInteger(i, 64);
    }

    @Override // p000X.InterfaceC165077nI
    public Integer BAB(int i) {
        return this.mResultSet.getNullableInteger(i, 65);
    }

    @Override // p000X.InterfaceC165077nI
    public Long BAC(int i) {
        return this.mResultSet.getNullableLong(i, 66);
    }

    @Override // p000X.InterfaceC165077nI
    public Integer BAD(int i) {
        return this.mResultSet.getNullableInteger(i, 67);
    }

    @Override // p000X.InterfaceC165077nI
    public int BAE(int i) {
        return this.mResultSet.getInteger(i, 61);
    }

    @Override // p000X.InterfaceC165077nI
    public Long BCS(int i) {
        return this.mResultSet.getNullableLong(i, 85);
    }

    @Override // p000X.InterfaceC165077nI
    public int BCy(int i) {
        return this.mResultSet.getInteger(i, 70);
    }

    @Override // p000X.InterfaceC165077nI
    public long BCz(int i) {
        return this.mResultSet.getLong(i, 73);
    }

    @Override // p000X.InterfaceC165077nI
    public Long BFk(int i) {
        return this.mResultSet.getNullableLong(i, 74);
    }

    @Override // p000X.InterfaceC165077nI
    public String BGf(int i) {
        return this.mResultSet.getString(i, 87);
    }

    @Override // p000X.InterfaceC165077nI
    public String BIV(int i) {
        return this.mResultSet.getString(i, 75);
    }

    @Override // p000X.InterfaceC165077nI
    public Integer BIf(int i) {
        return this.mResultSet.getNullableInteger(i, 94);
    }

    @Override // p000X.InterfaceC165077nI
    public long BJp(int i) {
        return this.mResultSet.getLong(i, 81);
    }

    @Override // p000X.InterfaceC165077nI
    public String BKu(int i) {
        return this.mResultSet.getString(i, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
    }

    @Override // p000X.InterfaceC165077nI
    public String BKv(int i) {
        return this.mResultSet.getString(i, 121);
    }

    @Override // p000X.InterfaceC165077nI
    public Integer BON(int i) {
        return this.mResultSet.getNullableInteger(i, 28);
    }

    @Override // p000X.InterfaceC165077nI
    public boolean BV5(int i) {
        return this.mResultSet.getBoolean(i, 13);
    }

    @Override // p000X.InterfaceC165077nI
    public boolean BWJ(int i) {
        return this.mResultSet.getBoolean(i, 0);
    }

    @Override // p000X.InterfaceC165077nI
    public boolean BWK(int i) {
        return this.mResultSet.getBoolean(i, 124);
    }

    @Override // p000X.InterfaceC165077nI
    public boolean BXo(int i) {
        return this.mResultSet.getBoolean(i, 69);
    }

    @Override // p000X.InterfaceC165077nI
    public boolean BZy(int i) {
        return this.mResultSet.getBoolean(i, 25);
    }

    @Override // p000X.InterfaceC165077nI
    public boolean Baa(int i) {
        return this.mResultSet.getBoolean(i, 68);
    }

    @Override // p000X.InterfaceC165077nI
    public boolean BcD(int i) {
        return this.mResultSet.getBoolean(i, 14);
    }

    @Override // p000X.InterfaceC165077nI
    public boolean BcE(int i) {
        return this.mResultSet.getBoolean(i, 26);
    }

    @Override // p000X.InterfaceC165077nI
    public boolean D7u(int i) {
        return this.mResultSet.getBoolean(i, 41);
    }

    @Override // p000X.InterfaceC165077nI
    public boolean D7w(int i) {
        return this.mResultSet.getBoolean(i, 42);
    }

    @Override // p000X.InterfaceC165077nI
    public boolean DLC(int i) {
        return this.mResultSet.getBoolean(i, 27);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.mResultSet.allRowsEqual(((ECS) obj).mResultSet);
    }

    @Override // p000X.InterfaceC165077nI
    public int getCount() {
        return this.mResultSet.getCount();
    }

    @Override // p000X.InterfaceC165077nI
    public String getName(int i) {
        return this.mResultSet.getString(i, 35);
    }

    public int hashCode() {
        return (int) this.mResultSet.allRowsHashCode();
    }
}
