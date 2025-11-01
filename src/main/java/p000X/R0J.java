package p000X;

import android.net.Uri;
import android.text.TextUtils;
import com.google.common.base.Charsets;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public final class R0J implements InterfaceC55612RlZ {
    public static final Pattern A00 = Pattern.compile("(.+?)(Z|((\\+|-|\u2212)(\\d\\d)(:?(\\d\\d))?))");

    @Override // p000X.InterfaceC55612RlZ
    public /* bridge */ /* synthetic */ Object CgQ(Uri uri, InputStream inputStream) throws IOException, NumberFormatException {
        String line = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8)).readLine();
        try {
            Matcher matcher = A00.matcher(line);
            if (!matcher.matches()) {
                throw new C152217Ae(AbstractC10760Rg.A0Z("Couldn't parse timestamp: ", line), null, 4, true);
            }
            String strGroup = matcher.group(1);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            long time = simpleDateFormat.parse(strGroup).getTime();
            if (!"Z".equals(matcher.group(2))) {
                long j = "+".equals(matcher.group(4)) ? 1L : -1L;
                long j2 = Long.parseLong(matcher.group(5));
                String strGroup2 = matcher.group(7);
                time -= j * ((((j2 * 60) + (TextUtils.isEmpty(strGroup2) ? 0L : Long.parseLong(strGroup2))) * 60) * 1000);
            }
            return Long.valueOf(time);
        } catch (ParseException e) {
            throw new C152217Ae(null, e, 4, true);
        }
    }
}
