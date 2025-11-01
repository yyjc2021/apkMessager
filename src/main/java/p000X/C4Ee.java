package p000X;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/* renamed from: X.4Ee, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4Ee extends AbstractC68683Cp {
    public static MappedByteBuffer A00(String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        File file = new File(str);
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileChannel channel = fileInputStream.getChannel();
                try {
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    map.order(ByteOrder.LITTLE_ENDIAN);
                    String strA00 = C1BS.A00(map, (int) file.length());
                    if (strA00.isEmpty()) {
                        channel.close();
                        fileInputStream.close();
                        return map;
                    }
                    C18960nH.A0O("MobileConfigMmapHandle", "Cannot validate \"%s\", err:%s", str, strA00);
                    channel.close();
                    fileInputStream.close();
                    return null;
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            C18960nH.A0L("MobileConfigMmapHandle", C18M.A00(688), e, str);
            return null;
        }
    }
}
