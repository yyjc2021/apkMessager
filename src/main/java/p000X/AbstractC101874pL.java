package p000X;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.4pL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC101874pL {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v52 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.DataInputStream] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.lang.Integer[]] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.lang.Byte[]] */
    /* JADX WARN: Type inference failed for: r8v15, types: [java.lang.Boolean[]] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Double[]] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Float[]] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Long[]] */
    public static final C101854pJ A00(byte[] bArr) throws IOException {
        ByteArrayInputStream byteArrayInputStream;
        byte[] bArr2;
        boolean z;
        int i;
        ?? dataInputStream;
        C24750yX.A0G(bArr, 0);
        int length = bArr.length;
        if (length > 10240) {
            throw AnonymousClass001.A0P("Data cannot occupy more than 10240 bytes when serialized");
        }
        if (length == 0) {
            return C101854pJ.A01;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            bArr2 = new byte[2];
            byteArrayInputStream.read(bArr2);
            z = false;
            if (bArr2[0] == -84 && bArr2[1] == -19) {
                z = true;
            }
            byteArrayInputStream.reset();
            i = 0;
        } catch (IOException | ClassNotFoundException e) {
            String str = AbstractC156547Vo.A00;
            C101804pE.A01();
            Log.e(str, "Error in Data#fromByteArray: ", e);
        }
        try {
            if (z) {
                dataInputStream = new ObjectInputStream(byteArrayInputStream);
                int i2 = dataInputStream.readInt();
                while (i < i2) {
                    String utf = dataInputStream.readUTF();
                    C24750yX.A0C(utf);
                    linkedHashMap.put(utf, dataInputStream.readObject());
                    i++;
                }
            } else {
                dataInputStream = new DataInputStream(byteArrayInputStream);
                short s = dataInputStream.readShort();
                if (s != -21521) {
                    throw C18O.A0V("Magic number doesn't match: ", s);
                }
                short s2 = dataInputStream.readShort();
                if (s2 != 1) {
                    throw C18O.A0V("Unsupported version number: ", s2);
                }
                int i3 = dataInputStream.readInt();
                while (i < i3) {
                    byte b = dataInputStream.readByte();
                    Object utf2 = null;
                    if (b != 0) {
                        if (b == 1) {
                            utf2 = Boolean.valueOf(dataInputStream.readBoolean());
                        } else if (b == 2) {
                            utf2 = Byte.valueOf(dataInputStream.readByte());
                        } else if (b == 3) {
                            utf2 = Integer.valueOf(dataInputStream.readInt());
                        } else if (b == 4) {
                            utf2 = Long.valueOf(dataInputStream.readLong());
                        } else if (b == 5) {
                            utf2 = Float.valueOf(dataInputStream.readFloat());
                        } else if (b == 6) {
                            utf2 = Double.valueOf(dataInputStream.readDouble());
                        } else if (b == 7) {
                            utf2 = dataInputStream.readUTF();
                        } else {
                            int i4 = 0;
                            if (b == 8) {
                                int i5 = dataInputStream.readInt();
                                ?? r8 = new Boolean[i5];
                                while (i4 < i5) {
                                    r8[i4] = Boolean.valueOf(dataInputStream.readBoolean());
                                    i4++;
                                }
                                utf2 = (Serializable) r8;
                            } else if (b == 9) {
                                int i6 = dataInputStream.readInt();
                                ?? r82 = new Byte[i6];
                                while (i4 < i6) {
                                    r82[i4] = Byte.valueOf(dataInputStream.readByte());
                                    i4++;
                                }
                                utf2 = (Serializable) r82;
                            } else if (b == 10) {
                                int i7 = dataInputStream.readInt();
                                ?? r83 = new Integer[i7];
                                while (i4 < i7) {
                                    r83[i4] = Integer.valueOf(dataInputStream.readInt());
                                    i4++;
                                }
                                utf2 = (Serializable) r83;
                            } else if (b == 11) {
                                int i8 = dataInputStream.readInt();
                                ?? r84 = new Long[i8];
                                while (i4 < i8) {
                                    r84[i4] = Long.valueOf(dataInputStream.readLong());
                                    i4++;
                                }
                                utf2 = (Serializable) r84;
                            } else if (b == 12) {
                                int i9 = dataInputStream.readInt();
                                ?? r85 = new Float[i9];
                                while (i4 < i9) {
                                    r85[i4] = Float.valueOf(dataInputStream.readFloat());
                                    i4++;
                                }
                                utf2 = (Serializable) r85;
                            } else if (b == 13) {
                                int i10 = dataInputStream.readInt();
                                ?? r86 = new Double[i10];
                                while (i4 < i10) {
                                    r86[i4] = Double.valueOf(dataInputStream.readDouble());
                                    i4++;
                                }
                                utf2 = (Serializable) r86;
                            } else {
                                if (b != 14) {
                                    throw C18O.A0V(AnonymousClass000.A00(55), b);
                                }
                                int i11 = dataInputStream.readInt();
                                ?? r2 = new String[i11];
                                while (i4 < i11) {
                                    String utf3 = dataInputStream.readUTF();
                                    if (C24750yX.areEqual(utf3, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                                        utf3 = null;
                                    }
                                    r2[i4] = utf3;
                                    i4++;
                                }
                                utf2 = (Serializable) r2;
                            }
                        }
                    }
                    String utf4 = dataInputStream.readUTF();
                    C24750yX.A0C(utf4);
                    linkedHashMap.put(utf4, utf2);
                    i++;
                }
            }
            dataInputStream.close();
            return new C101854pJ(linkedHashMap);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(bArr2, th);
                throw th2;
            }
        }
    }

    public static final byte[] A01(C101854pJ c101854pJ) {
        int i;
        String str;
        Double d;
        Float f;
        Long l;
        Integer num;
        Byte b;
        Boolean bool;
        byte bByteValue;
        C24750yX.A0G(c101854pJ, 0);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeShort(-21521);
                dataOutputStream.writeShort(1);
                Map map = c101854pJ.A00;
                dataOutputStream.writeInt(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value == null) {
                        bByteValue = 0;
                    } else {
                        if (value instanceof Boolean) {
                            dataOutputStream.writeByte(1);
                            dataOutputStream.writeBoolean(((Boolean) value).booleanValue());
                        } else if (value instanceof Byte) {
                            dataOutputStream.writeByte(2);
                            bByteValue = ((Number) value).byteValue();
                        } else if (value instanceof Integer) {
                            dataOutputStream.writeByte(3);
                            dataOutputStream.writeInt(AnonymousClass001.A01(value));
                        } else if (value instanceof Long) {
                            dataOutputStream.writeByte(4);
                            dataOutputStream.writeLong(AnonymousClass001.A07(value));
                        } else if (value instanceof Float) {
                            dataOutputStream.writeByte(5);
                            dataOutputStream.writeFloat(C18N.A00(value));
                        } else if (value instanceof Double) {
                            dataOutputStream.writeByte(6);
                            dataOutputStream.writeDouble(((Number) value).doubleValue());
                        } else if (value instanceof String) {
                            dataOutputStream.writeByte(7);
                            dataOutputStream.writeUTF((String) value);
                        } else {
                            if (!(value instanceof Object[])) {
                                Class<?> cls = value.getClass();
                                Map map2 = C08O.A03;
                                C24750yX.A0G(cls, 1);
                                throw AbstractC10760Rg.A04("Unsupported value type ", AbstractC069208n.A01(cls));
                            }
                            Object[] objArr = (Object[]) value;
                            Class<?> cls2 = objArr.getClass();
                            C08O c08oA1G = AbstractC93734aB.A1G(cls2);
                            if (AbstractC93744aC.A1U(Boolean[].class, c08oA1G)) {
                                i = 8;
                            } else if (AbstractC93744aC.A1U(Byte[].class, c08oA1G)) {
                                i = 9;
                            } else if (AbstractC93744aC.A1U(Integer[].class, c08oA1G)) {
                                i = 10;
                            } else if (AbstractC93744aC.A1U(Long[].class, c08oA1G)) {
                                i = 11;
                            } else if (AbstractC93744aC.A1U(Float[].class, c08oA1G)) {
                                i = 12;
                            } else if (AbstractC93744aC.A1U(Double[].class, c08oA1G)) {
                                i = 13;
                            } else {
                                if (!AbstractC93744aC.A1U(String[].class, c08oA1G)) {
                                    C24750yX.A0G(cls2, 1);
                                    throw AbstractC10760Rg.A04("Unsupported value type ", AbstractC069208n.A00(cls2));
                                }
                                i = 14;
                            }
                            dataOutputStream.writeByte(i);
                            dataOutputStream.writeInt(objArr.length);
                            for (Object obj : objArr) {
                                if (i == 8) {
                                    dataOutputStream.writeBoolean((!(obj instanceof Boolean) || (bool = (Boolean) obj) == null) ? false : bool.booleanValue());
                                } else if (i == 9) {
                                    dataOutputStream.writeByte((!(obj instanceof Byte) || (b = (Byte) obj) == null) ? (byte) 0 : b.byteValue());
                                } else if (i == 10) {
                                    dataOutputStream.writeInt((!(obj instanceof Integer) || (num = (Integer) obj) == null) ? 0 : num.intValue());
                                } else if (i == 11) {
                                    dataOutputStream.writeLong((!(obj instanceof Long) || (l = (Long) obj) == null) ? 0L : l.longValue());
                                } else if (i == 12) {
                                    dataOutputStream.writeFloat((!(obj instanceof Float) || (f = (Float) obj) == null) ? 0.0f : f.floatValue());
                                } else if (i == 13) {
                                    dataOutputStream.writeDouble((!(obj instanceof Double) || (d = (Double) obj) == null) ? 0.0d : d.doubleValue());
                                } else {
                                    if (!(obj instanceof String) || (str = (String) obj) == null) {
                                        str = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                                    }
                                    dataOutputStream.writeUTF(str);
                                }
                            }
                        }
                        dataOutputStream.writeUTF(str2);
                    }
                    dataOutputStream.writeByte(bByteValue);
                    dataOutputStream.writeUTF(str2);
                }
                dataOutputStream.flush();
                if (dataOutputStream.size() > 10240) {
                    throw AnonymousClass001.A0P("Data cannot occupy more than 10240 bytes when serialized");
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                dataOutputStream.close();
                C24750yX.A0C(byteArray);
                return byteArray;
            } finally {
            }
        } catch (IOException e) {
            String str3 = AbstractC156547Vo.A00;
            C101804pE.A01();
            Log.e(str3, "Error in Data#toByteArray: ", e);
            return new byte[0];
        }
    }
}
